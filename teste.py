import math, subprocess, sys

def run(*a):
    return subprocess.run([sys.executable, 'executar.py', *a], capture_output=True)
for args, expected in [(('comprimento', 'km', 'm', '2'), 2000), (('temperatura', 'F', 'C', '32'), 0), (('peso', 'lb', 'kg', '1'), 0.45359237), (('volume', 'L', 'mL', '2'), 2000), (('velocidade', 'km/h', 'm/s', '36'), 10)]:
    r = run(*args)
    assert r.returncode == 0 and abs(float(r.stdout) - expected) < 1e-08, (args, r.stderr)
assert run('temperatura', 'K', 'C', '-1').returncode != 0
invalido = run('peso', 'kg', 'm', '1')
assert invalido.returncode != 0 and b'unidade' in invalido.stderr.lower()
representavel = run('temperatura', 'F', 'C', '1e308')
assert representavel.returncode == 0
assert math.isclose(float(representavel.stdout), 1e308 * (5 / 9))
assert run('temperatura', 'C', 'F', '1e308').returncode != 0
print('OK')
