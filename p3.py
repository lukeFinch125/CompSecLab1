def generateKeys():
    p = "F7E75FDC469067FFDC4E847C51F452DF"
    q = "E85CED54AF57E53E092113E62F436F4F"
    e = "0D88C3"

    p_int = int(p, 16)
    q_int = int(q, 16)
    e_int = int(e, 16)

    n_int = int(p, 16) * int(q, 16)
    phi = (p_int - 1) * (q_int - 1)

    publicKey = (e_int, n_int)

    d_int = modInverse(e, phi)

    return e_int, d_int, n_int

def modInverse(e, phi):
    for d in range(2, phi):
        if (e * d) % phi == 1:
            return d
    return -1

def mod(base, expo, mod):
    res = 1
    base = base % mod
    while expo > 0:
        if expo & 1:
            res = (res * base) % mod
        base = (base * base) % mod
        expo = expo // 2
    return res

def encrypt(m, e, n):
    return mod(m, e, n)

def decrypt(c, d, n):
    return mod(c, d, n)

if __name__ == "__main__":
    e, d, n = generateKeys()

    print(f"Public Key: {e}, {n}")
    print(f"private key: {d}, {n}")

    message = "E4589A34209"

    print(f"message: {message}")

    


