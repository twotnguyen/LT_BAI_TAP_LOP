#!/usr/bin/env python3
"""Cập nhật bảng code trong báo cáo .docx theo cấu hình JSON.

Cách dùng:
    python3 build_bao_cao.py config.json

Config (JSON), xem ../examples/buoi3.json:
  docx        đường dẫn file .docx báo cáo cần cập nhật (sẽ được ghi đè sau khi sao lưu)
  backup_dir  thư mục sao lưu (dùng thư mục scratchpad, không để trong thư mục bài)
  base_dir    thư mục gốc của buổi; đường dẫn file trong config tính từ đây
  groups      [{"title": "...", "items": [item, ...]}, ...]
  item:       {"label": "VD01-1", "files": ["VD1/VD1-1.java", ...],
               "desc": ["- Đề: ...", "- Mở rộng: ..."],        # dùng khi dòng mới
               "extra_desc": ["- Biến thể: ..."]}              # thêm vào cuối cột Kết quả

Quy tắc:
  - Cột Bài tập: giữ nguyên text label.
  - Cột Code: thay toàn bộ bằng mã nguồn của các file trong "files" (đúng thứ tự).
  - Cột Kết quả: nếu dòng đã có (cùng label) thì GIỮ NGUYÊN (có thể có ảnh do người dùng chụp),
    chỉ thêm "extra_desc" nếu có. Nếu là dòng mới thì điền "desc". Không tạo ảnh.
  - Cột Điểm: không đụng tới.
  - Dòng tiêu đề, dòng TỔNG ĐIỂM giữ nguyên. Dòng nhóm lấy từ một dòng nhóm có sẵn.
"""
import html, json, os, re, shutil, sys, time, xml.dom.minidom, zipfile

SP = '<w:pPr><w:spacing w:before="0" w:after="0" w:line="240" w:lineRule="auto"/></w:pPr>'


def esc(s):
    return html.escape(s, quote=False)


def label_p(t):
    return (f'<w:p>{SP}<w:r><w:rPr><w:b/><w:sz w:val="18"/><w:szCs w:val="18"/></w:rPr>'
            f'<w:t xml:space="preserve">{esc(t)}</w:t></w:r></w:p>')


def desc_p(t):
    return (f'<w:p>{SP}<w:r><w:rPr><w:sz w:val="18"/><w:szCs w:val="18"/></w:rPr>'
            f'<w:t xml:space="preserve">{esc(t)}</w:t></w:r></w:p>')


def code_p(t):
    t = t if t.strip() else ' '
    return (f'<w:p>{SP}<w:r><w:rPr><w:rFonts w:ascii="Courier New" w:hAnsi="Courier New" w:cs="Courier New"/>'
            f'<w:sz w:val="16"/><w:szCs w:val="16"/></w:rPr><w:t xml:space="preserve">{esc(t)}</w:t></w:r></w:p>')


def role(f):
    """Nhãn vai trò của file theo tên: đề, đề theo pha, mở rộng, mở rộng theo pha."""
    if f.endswith('-MR.2.java'):
        return 'mở rộng, theo pha'
    if f.endswith('-MR.java'):
        return 'mở rộng'
    if f.endswith('.2.java'):
        return 'đề, theo pha'
    return 'đề'


def code_block(base, f):
    with open(os.path.join(base, f), encoding='utf8') as fh:
        lines = fh.read().rstrip('\n').split('\n')
    return label_p(f'Mã nguồn ({role(f)}): {f}') + ''.join(code_p(l) for l in lines)


def code_cell(base, files):
    spacer = '<w:p>' + SP + '</w:p>'
    return spacer.join(code_block(base, f) for f in files)


def strip_ids(s):
    return re.sub(r' w14:(paraId|textId)="[^"]*"', '', s)


def cells_of(row):
    return re.findall(r'<w:tc>.*?</w:tc>', row, re.S)


def set_cell(row, idx, inner):
    old = cells_of(row)[idx]
    tcpr = re.search(r'<w:tcPr>.*?</w:tcPr>', old, re.S).group(0)
    return row.replace(old, '<w:tc>' + tcpr + inner + '</w:tc>', 1)


def append_to_cell(row, idx, extra):
    old = cells_of(row)[idx]
    return row.replace(old, old[:-len('</w:tc>')] + extra + '</w:tc>', 1)


def cell_text(cell):
    s = re.sub(r'</w:p>', ' ', cell)
    return re.sub(r'\s+', ' ', re.sub(r'<[^>]+>', '', s)).strip()


def main(cfg_path):
    with open(cfg_path, encoding='utf8') as fh:
        cfg = json.load(fh)
    docx, base = cfg['docx'], cfg['base_dir']

    os.makedirs(cfg['backup_dir'], exist_ok=True)
    backup = os.path.join(cfg['backup_dir'], os.path.basename(docx)[:-5]
                          + time.strftime('_%Y%m%d-%H%M%S') + '.docx')
    shutil.copy2(docx, backup)
    print('Sao lưu:', backup)

    zin = zipfile.ZipFile(docx)
    x = zin.read('word/document.xml').decode('utf8')

    # Điền Họ tên / MSSV nếu có trong config và dòng đang trống ở cuối đoạn
    if 'student' in cfg:
        st = cfg['student']
        for lbl, val in [(st.get('name_label', 'Họ tên sinh viên:'), st.get('name', '')),
                         ('MSSV:', st.get('mssv', ''))]:
            if not val:
                continue
            x = re.sub(
                r'(<w:p[ >](?:(?!</w:p>).)*' + re.escape(lbl) + r'\s*</w:t></w:r>)(</w:p>)',
                lambda m: m.group(1) + f'<w:r><w:t xml:space="preserve"> {esc(val)}</w:t></w:r>' + m.group(2),
                x, count=1, flags=re.S
            )

    rows = re.findall(r'<w:tr[ >].*?</w:tr>', x, re.S)
    start = x.index(rows[0])
    end = x.index(rows[-1]) + len(rows[-1])
    assert len(re.findall(r'<w:tr[ >]', x[start:end])) == len(rows), 'Bảng không liền mạch'

    # Dòng có sẵn theo nhãn (cột 0), để giữ lại cột Kết quả (ảnh) của dòng đã làm
    existing = {}
    group_tpl = item_tpl = None
    for r in rows[1:-1]:
        c = cells_of(r)
        label = cell_text(c[0])
        if len(c) == 4 and cell_text(c[1]) == '' and cell_text(c[2]) == '' and '<w:drawing' not in r and label:
            # Nếu cột 0 là tên nhóm (hoặc mục chưa điền): kiểm tra tiếp có phải mục (VDxx / Điểm ...) hay nhóm
            if not re.match(r'^(VD|BT|TH)\d', label, re.I) and not re.match(r'^Điểm\b', label, re.I):
                group_tpl = group_tpl or r
                continue
        if len(c) == 4 and label:
            existing[label] = r
            item_tpl = item_tpl or r
    if item_tpl is None:
        sys.exit('Không tìm thấy dòng mục mẫu. Kiểm tra lại bảng trong báo cáo.')

    def update_result_cell(r, item):
        res_cell = cells_of(r)[2]
        if cell_text(res_cell) == '' and '<w:drawing' not in res_cell:
            return set_cell(r, 2, ''.join(desc_p(t) for t in item.get('desc', [])))
        todo = [t for t in item.get('extra_desc', []) if esc(t) not in res_cell]
        if todo:
            return append_to_cell(r, 2, ''.join(desc_p(t) for t in todo))
        return r

    if group_tpl is None:
        # Bảng phẳng (không có dòng nhóm, làm cuốn chiếu): cập nhật tại chỗ các dòng khớp label, giữ nguyên các dòng khác
        items_by_label = {it['label']: it for g in cfg['groups'] for it in g['items']}
        new_rows = [rows[0]]
        for r in rows[1:-1]:
            c = cells_of(r)
            lbl = cell_text(c[0]) if len(c) == 4 else ''
            matched = next((it for k, it in items_by_label.items() if lbl == k or lbl.startswith(k + ' ') or lbl.startswith(k + '(')), None)
            if matched:
                r = set_cell(r, 1, code_cell(base, matched['files']))
                r = update_result_cell(r, matched)
            new_rows.append(r)
        new_rows.append(rows[-1])
    else:
        def group_row(title):
            r = strip_ids(group_tpl)
            old = re.search(r'<w:t[^>]*>[^<]*</w:t>', r).group(0)
            return r.replace(old, f'<w:t xml:space="preserve">{esc(title)}</w:t>', 1)

        def item_row(item):
            label = item['label']
            if label in existing:
                r = existing[label]
                r = set_cell(r, 1, code_cell(base, item['files']))
                return update_result_cell(r, item)
            r = strip_ids(item_tpl)
            r = re.sub(r'(<w:t[^>]*>)[^<]*(</w:t>)', lambda m: f'{m.group(1)}{esc(label)}{m.group(2)}', r, count=1)
            r = set_cell(r, 1, code_cell(base, item['files']))
            r = set_cell(r, 2, ''.join(desc_p(t) for t in item.get('desc', [])))
            return r

        new_rows = [rows[0]]
        for g in cfg['groups']:
            new_rows.append(group_row(g['title']))
            for it in g['items']:
                new_rows.append(item_row(it))
        new_rows.append(rows[-1])

    x2 = x[:start] + ''.join(new_rows) + x[end:]
    xml.dom.minidom.parseString(x2.encode('utf8'))   # kiểm tra XML hợp lệ

    tmp = docx + '.tmp'
    with zipfile.ZipFile(tmp, 'w', zipfile.ZIP_DEFLATED) as zout:
        for info in zin.infolist():
            data = x2.encode('utf8') if info.filename == 'word/document.xml' else zin.read(info.filename)
            zout.writestr(info, data)
    zin.close()
    shutil.move(tmp, docx)
    print(f'Đã cập nhật {docx}: {len(new_rows)} dòng trong bảng')


if __name__ == '__main__':
    if len(sys.argv) != 2:
        sys.exit(__doc__)
    main(sys.argv[1])
