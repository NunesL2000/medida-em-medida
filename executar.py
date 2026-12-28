import os, shutil, subprocess, sys
from pathlib import Path
candidates = [Path(os.environ.get('JAVA_HOME', '')) / 'bin' / 'java.exe', Path('C:\\Program Files\\Java\\jdk-27\\bin\\java.exe')]
java = next((str(p) for p in candidates if p.is_file()), None) or shutil.which('java')
if not java:
    sys.exit('Java não encontrado; defina JAVA_HOME.')
raise SystemExit(subprocess.call([java, str(Path(__file__).with_name('Conversor.java')), *sys.argv[1:]]))
