import os, re, subprocess, time, xml.etree.ElementTree as ET
PKG = 'com.i3mitrakosh.papersnap'
OUT = 'shots'
os.makedirs(OUT, exist_ok=True)

def adb(*a, out=False):
    r = subprocess.run(['adb', *a], capture_output=True)
    return r.stdout if out else r.stdout.decode(errors='replace') + r.stderr.decode(errors='replace')

def nodes():
    adb('shell', 'uiautomator', 'dump', '/sdcard/ui.xml')
    try:
        return list(ET.fromstring(adb('shell', 'cat', '/sdcard/ui.xml')).iter('node'))
    except ET.ParseError:
        return []

def describe(label):
    print('--- UI at', label)
    for n in nodes():
        rid, text, desc = n.get('resource-id', ''), n.get('text', ''), n.get('content-desc', '')
        if rid or text or desc:
            print(' ', rid.split('/')[-1], '|', text[:60], '|', desc[:60])

def tap(rid=None, text=None, wait=3):
    for n in nodes():
        if (rid and n.get('resource-id', '').split('/')[-1] == rid) or (text and re.fullmatch(text, n.get('text', ''), re.I)):
            x1, y1, x2, y2 = map(int, re.findall(r'\d+', n.get('bounds')))
            adb('shell', 'input', 'tap', str((x1 + x2) // 2), str((y1 + y2) // 2))
            time.sleep(wait)
            return True
    print('NOT FOUND', rid or text)
    return False

def shot(name):
    open(f'{OUT}/{name}.png', 'wb').write(adb('exec-out', 'screencap', '-p', out=True))
    describe(name)

def start():
    adb('shell', 'am', 'force-stop', PKG)
    adb('shell', 'am', 'start', '-W', '-n', PKG + '/.MainActivity')
    time.sleep(8)

print(adb('install', '-g', 'apk/' + os.listdir('apk')[0]))
adb('shell', 'settings', 'put', 'global', 'hide_error_dialogs', '1')
time.sleep(60)
adb('shell', 'am', 'broadcast', '-a', 'android.intent.action.CLOSE_SYSTEM_DIALOGS')
adb('push', 'tools/screenshots/sample.jpg', '/sdcard/Pictures/sample.jpg')
print(adb('shell', 'am', 'broadcast', '-a', 'android.intent.action.MEDIA_SCANNER_SCAN_FILE', '-d', 'file:///sdcard/Pictures/sample.jpg'))
time.sleep(5)

start()
shot('01-camera')
if tap('button_camera_options'):
    shot('02-options')
    adb('shell', 'input', 'keyevent', 'BACK'); time.sleep(2)

q = adb('shell', 'content', 'query', '--uri', 'content://media/external/images/media', '--projection', '_id:_display_name')
print(q)
m = re.search(r'_id=(\d+), _display_name=sample\.jpg', q)
uri = f'content://media/external/images/media/{m.group(1)}'
adb('shell', 'am', 'force-stop', PKG)
print(adb('shell', 'am', 'start', '-W', '-a', 'android.intent.action.VIEW', '-d', uri, '-t', 'image/jpeg',
          '--grant-read-uri-permission', '-n', PKG + '/.MainActivity'))
time.sleep(12)
shot('03-after-import')
tap('button_confirm', wait=8)
shot('04-crop')
tap('button_crop', wait=12)
shot('05-cropped')
if tap('button_process', wait=40):
    shot('06-text-recognition')
if tap('button_ocr_review', wait=5):
    shot('07-text-review')
    tap('button_back')
tap('button_process', wait=10) or tap(text='next|continue|export', wait=10)
shot('08-export')
if tap('button_options'):
    shot('09-export-options')
    adb('shell', 'input', 'keyevent', 'BACK'); time.sleep(2)
if tap('button_export', wait=8):
    shot('10-save-pdf')
    tap(text='save', wait=15)
    shot('11-saved')
start()
if tap('button_open_library_cam', wait=5):
    shot('12-library')
log = adb('logcat', '-d')
open(f'{OUT}/crashes.txt', 'w').write('\n'.join(l for l in log.splitlines() if 'FATAL' in l or 'AndroidRuntime' in l))
