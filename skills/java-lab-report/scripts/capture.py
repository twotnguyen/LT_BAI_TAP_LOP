"""Chạy chương trình trong pseudo-terminal (như gõ tay), rồi render transcript thành ảnh kiểu Terminal."""
import os, pty, select, subprocess, time
from PIL import Image, ImageDraw, ImageFont

# Font monospace có đủ chữ tiếng Việt (Menlo thiếu ễ). Thử lần lượt, lấy cái đầu tiên có sẵn.
FONT_CANDIDATES = [
    '/System/Library/Fonts/Supplemental/Courier New.ttf',
    '/Library/Fonts/Courier New.ttf',
    '/usr/share/fonts/truetype/dejavu/DejaVuSansMono.ttf',
]
FONT_PATH = next((f for f in FONT_CANDIDATES if os.path.exists(f)), FONT_CANDIDATES[0])
FONT_SIZE = 22
PAD = 28
LINE_H = int(FONT_SIZE * 1.45)
BAR_H = 56
BG = (30, 30, 30)
BAR = (58, 58, 60)
FG = (230, 230, 230)
PROMPT = (120, 220, 130)
CMD = (255, 255, 255)
DOTS = [(255, 95, 86), (255, 189, 46), (39, 201, 63)]


def session(args, stdin_text, cwd):
    """Trả về transcript y như terminal: có echo phần người dùng gõ."""
    inputs = stdin_text.split('\n')[:-1] if stdin_text else []
    master, slave = pty.openpty()
    env = dict(os.environ)
    env.setdefault('LANG', 'en_US.UTF-8')
    env.setdefault('LC_ALL', 'en_US.UTF-8')
    p = subprocess.Popen(args, stdin=slave, stdout=slave, stderr=slave, cwd=cwd, env=env, close_fds=True)
    os.close(slave)
    data = b''
    deadline = time.time() + 15
    while time.time() < deadline:
        r, _, _ = select.select([master], [], [], 0.4)
        if r:
            try:
                chunk = os.read(master, 4096)
            except OSError:
                break
            if not chunk:
                break
            data += chunk
        else:
            # Im lặng: chương trình đang chờ nhập, hoặc đã kết thúc
            if p.poll() is not None:
                break
            if inputs:
                line = inputs.pop(0)
                os.write(master, (line + '\n').encode('utf-8'))
    p.wait(timeout=5)
    try:
        while True:
            r, _, _ = select.select([master], [], [], 0.2)
            if not r:
                break
            chunk = os.read(master, 4096)
            if not chunk:
                break
            data += chunk
    except OSError:
        pass
    os.close(master)
    text = data.decode('utf-8', errors='replace').replace('\r\n', '\n').replace('\r', '')
    return text.rstrip('\n')


def render(blocks, out_path):
    """blocks: danh sách (lệnh_hiển_thị, transcript). Vẽ ảnh kiểu cửa sổ Terminal."""
    font = ImageFont.truetype(FONT_PATH, FONT_SIZE)
    cw = font.getlength('M')
    lines = []  # (text, is_command)
    for i, (cmd, out) in enumerate(blocks):
        if i:
            lines.append(('', False))
        lines.append(('$ ' + cmd, True))
        for l in out.split('\n'):
            # Byte điều khiển 0x80-0x9F (phần của chữ có dấu) không hiện trên terminal thật
            lines.append((''.join(c for c in l if not 0x80 <= ord(c) < 0xA0), False))
    max_chars = max(len(t) for t, _ in lines)
    width = int(max_chars * cw) + PAD * 2
    height = BAR_H + PAD * 2 + LINE_H * len(lines)
    img = Image.new('RGB', (width, height), BG)
    d = ImageDraw.Draw(img)
    d.rectangle([0, 0, width, BAR_H], fill=BAR)
    for i, c in enumerate(DOTS):
        x = 22 + i * 26
        d.ellipse([x, BAR_H // 2 - 8, x + 16, BAR_H // 2 + 8], fill=c)
    y = BAR_H + PAD
    for text, is_cmd in lines:
        if is_cmd:
            d.text((PAD, y), '$ ', font=font, fill=PROMPT)
            d.text((PAD + 2 * cw, y), text[2:], font=font, fill=CMD)
        else:
            d.text((PAD, y), text, font=font, fill=FG)
        y += LINE_H
    img.save(out_path)
    return out_path
