"""Dựng báo cáo bài tập .docx theo mẫu bảng chấm (4 cột: Bài tập | Code | Kết quả | Điểm).

Cách dùng:
    python3 build_report.py config.json

Config (JSON) — xem examples/buoi2-2.json:
  src_dir       thư mục chứa các file .java
  template      file .docx mẫu (bảng chấm có sẵn: hàng tiêu đề, hàng mục, hàng TỔNG)
  out           file .docx đầu ra
  student       {"name": ..., "mssv": ...}
  title_old     chuỗi trong tiêu đề mẫu cần đổi, ví dụ "2-1"
  title_new     chuỗi thay thế, ví dụ "2-2"
  groups        danh sách nhóm: {"title": ..., "items": [...]}
                item: {"key": "VD01_1", "label": "VD01-1", "runs": [...]}
                run:  {"args": [...tham số thêm], "stdin": "\\n" hoặc null, "note": "..."}
                       key = tên class Java (không có .java)
Script biên dịch tất cả class trong config vào bin/ rồi chạy từng lần (run) trong pseudo-terminal,
render ảnh kiểu Terminal và chèn vào cột Kết quả. Cột Code là mã nguồn đầy đủ.
"""
import json, os, re, subprocess, sys, tempfile, zipfile
from xml.sax.saxutils import escape
from PIL import Image

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import capture

MAX_LINES = 16   # output dài hơn thì rút gọn giữa (giữ 12 dòng đầu, 2 dòng cuối)


def para(text, bold=False, mono=True, size=16):
    rpr = ''
    if mono:
        rpr += '<w:rFonts w:ascii="Courier New" w:hAnsi="Courier New" w:cs="Courier New"/>'
    if bold:
        rpr += '<w:b/>'
    rpr += f'<w:sz w:val="{size}"/><w:szCs w:val="{size}"/>'
    return (f'<w:p><w:pPr><w:spacing w:before="0" w:after="0" w:line="240" w:lineRule="auto"/></w:pPr>'
            f'<w:r><w:rPr>{rpr}</w:rPr><w:t xml:space="preserve">{escape(text)}</w:t></w:r></w:p>')


def shorten(text):
    lines = text.split('\n')
    if len(lines) <= MAX_LINES:
        return text
    head, tail = 12, 2
    hidden = len(lines) - head - tail
    return '\n'.join(lines[:head] + [f'... (bỏ {hidden} dòng ở giữa) ...'] + lines[-tail:])


def drawing_para(uid, png):
    w, h = Image.open(png).size
    cx = int(3.4 * 914400)           # vừa cột Kết quả
    cy = int(cx * h / w)
    rid, pid = f'rIdKQ{uid}', 500 + uid
    A = 'http://schemas.openxmlformats.org/drawingml/2006/main'
    PIC = 'http://schemas.openxmlformats.org/drawingml/2006/picture'
    return (f'<w:p><w:pPr><w:spacing w:before="60" w:after="60"/></w:pPr><w:r><w:drawing>'
            f'<wp:inline distT="0" distB="0" distL="0" distR="0"><wp:extent cx="{cx}" cy="{cy}"/>'
            f'<wp:effectExtent l="0" t="0" r="0" b="0"/><wp:docPr id="{pid}" name="Ket qua {uid}"/>'
            f'<wp:cNvGraphicFramePr><a:graphicFrameLocks xmlns:a="{A}" noChangeAspect="1"/></wp:cNvGraphicFramePr>'
            f'<a:graphic xmlns:a="{A}"><a:graphicData uri="{PIC}">'
            f'<pic:pic xmlns:pic="{PIC}"><pic:nvPicPr><pic:cNvPr id="{pid}" name="ketqua{uid}.png"/><pic:cNvPicPr/></pic:nvPicPr>'
            f'<pic:blipFill><a:blip r:embed="{rid}"/><a:stretch><a:fillRect/></a:stretch></pic:blipFill>'
            f'<pic:spPr><a:xfrm><a:off x="0" y="0"/><a:ext cx="{cx}" cy="{cy}"/></a:xfrm>'
            f'<a:prstGeom prst="rect"><a:avLst/></a:prstGeom></pic:spPr></pic:pic>'
            f'</a:graphicData></a:graphic></wp:inline></w:drawing></w:r></w:p>')


def fill_cell(cell_xml, paras):
    m = re.match(r'(<w:tc>)(<w:tcPr>.*?</w:tcPr>)?', cell_xml, re.S)
    assert m, 'ô không có tcPr'
    return m.group(0) + ''.join(paras) + '</w:tc>'


def rebuild_row(row_xml, cells, new):
    out, last = [], 0
    for i, c in enumerate(cells):
        out.append(row_xml[last:c.start()])
        out.append(new.get(i, c.group(0)))
        last = c.end()
    out.append(row_xml[last:])
    return ''.join(out)


def main(cfg_path):
    cfg = json.load(open(cfg_path, encoding='utf8'))
    src, bin_dir = cfg['src_dir'], os.path.join(cfg['src_dir'], 'bin')
    work = tempfile.mkdtemp(prefix='bao_cao_')
    keys = [it['key'] for g in cfg['groups'] for it in g['items']]

    subprocess.run(['rm', '-rf', bin_dir], check=True)
    os.makedirs(bin_dir)
    subprocess.run(['javac', '-encoding', 'UTF-8', '-d', bin_dir] +
                   [os.path.join(src, k + '.java') for k in keys], check=True)

    z = zipfile.ZipFile(cfg['template'])
    files = {n: z.read(n) for n in z.namelist()}
    z.close()
    doc = files['word/document.xml'].decode('utf8')

    # Tiêu đề, họ tên, MSSV
    assert doc.count(cfg['title_old'] + '</w:t>') == 1, 'không tìm thấy tiêu đề mẫu'
    doc = doc.replace(cfg['title_old'] + '</w:t>', cfg['title_new'] + '</w:t>')
    for label, value in [(cfg['student'].get('name_label', 'Họ tên SV:'), cfg['student']['name']), ('MSSV:', cfg['student']['mssv'])]:
        doc, n = re.subn(r'(<w:p[ >](?:(?!</w:p>).)*' + re.escape(label) + r'(?:(?!</w:p>).)*)(</w:p>)',
                         lambda m: m.group(1) + f'<w:r><w:t xml:space="preserve"> {value}</w:t></w:r>' + m.group(2),
                         doc, flags=re.S)
        assert n == 1, f'không tìm thấy dòng {label}'

    # Bảng: giữ tblPr, tblGrid, hàng tiêu đề, hàng mục mẫu, hàng TỔNG
    tbl = re.search(r'<w:tbl>.*?</w:tbl>', doc, re.S).group(0)
    rows = re.findall(r'<w:tr[ >].*?</w:tr>', tbl, re.S)
    prefix = tbl[:tbl.index('<w:tr')]
    suffix = tbl[tbl.rindex('</w:tr>') + len('</w:tr>'):]
    header_row, section_row, item_row, total_row = rows[0], rows[1], rows[2], rows[-1]

    media, new_rows, uid = [], [header_row], 0
    for group in cfg['groups']:
        sec_cells = list(re.finditer(r'<w:tc>.*?</w:tc>', section_row, re.S))
        new_rows.append(rebuild_row(section_row, sec_cells, {
            0: fill_cell(sec_cells[0].group(0), [para(group['title'], bold=True, mono=False, size=20)])}))
        for item in group['items']:
            uid += 1
            cells = list(re.finditer(r'<w:tc>.*?</w:tc>', item_row, re.S))
            assert len(cells) == 4, 'hàng mục mẫu phải có 4 ô'
            ps_code = [para(f"Mã nguồn: {item['key']}.java", bold=True, mono=False, size=18)]
            ps_code += [para(l if l else ' ') for l in
                        open(os.path.join(src, item['key'] + '.java'), encoding='utf8').read().rstrip('\n').split('\n')]
            ps_res = []
            for j, run in enumerate(item['runs']):
                ps_res.append(para(f"- {run['note']}", mono=False, size=18))
                args = ['java', '-cp', bin_dir, item['key']] + run.get('args', [])
                text = capture.session(args, run.get('stdin'), src)
                png = os.path.join(work, f'{item["key"]}_{j}.png')
                shown = ' '.join(['java', '-cp', 'bin', item['key']] + run.get('args', []))
                capture.render([(shown, shorten(text))], png)
                media.append((uid * 10 + j, png))
                ps_res.append(drawing_para(uid * 10 + j, png))
            new_rows.append(rebuild_row(item_row, cells, {
                0: fill_cell(cells[0].group(0), [para(item['label'], bold=True, mono=False, size=18)]),
                1: fill_cell(cells[1].group(0), ps_code),
                2: fill_cell(cells[2].group(0), ps_res),
            }))
            print('da xu ly', item['key'])
    new_rows.append(total_row)
    doc = doc.replace(tbl, prefix + ''.join(new_rows) + suffix)

    # Gắn ảnh vào gói docx
    rels = files['word/_rels/document.xml.rels'].decode('utf8')
    add = ''.join(
        f'<Relationship Id="rIdKQ{uid}" Type="http://schemas.openxmlformats.org/officeDocument/2006/relationships/image" '
        f'Target="media/ketqua{uid}.png"/>' for uid, _ in media)
    for uid, png in media:
        files[f'word/media/ketqua{uid}.png'] = open(png, 'rb').read()
    files['word/_rels/document.xml.rels'] = rels.replace('</Relationships>', add + '</Relationships>').encode('utf8')
    ct = files['[Content_Types].xml'].decode('utf8')
    if 'Extension="png"' not in ct:
        ct = ct.replace('<Default Extension="rels"', '<Default Extension="png" ContentType="image/png"/><Default Extension="rels"', 1)
    files['[Content_Types].xml'] = ct.encode('utf8')
    files['word/document.xml'] = doc.encode('utf8')

    names = sorted(files, key=lambda n: (n != '[Content_Types].xml', n))
    with zipfile.ZipFile(cfg['out'], 'w', zipfile.ZIP_DEFLATED) as zo:
        for n in names:
            zo.writestr(n, files[n])
    print('da ghi', cfg['out'])


if __name__ == '__main__':
    main(sys.argv[1])
