class VigenereCipher:
    def __init__(self, key):
        if not key:
            raise ValueError("Key must be non-empty")
        self.key = [int(k) for k in key.split()]

    def shiftLetter(self, letter, shift):
        alphabet = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'
        if letter not in alphabet:
            return letter
        idx = alphabet.index(letter)
        new_idx = (idx + shift) % len(alphabet)
        return alphabet[new_idx]

    def encode(self, message):
        encodedMessage = ''
        for i, char in enumerate(message):
            shift = self.key[i % len(self.key)]
            encodedMessage += self.shiftLetter(char, shift)
        return encodedMessage


def main():
    key = "4 1 2 3"
    message = "LAUNCHTHEATTACKATONEPM"

    cipher = VigenereCipher(key)
    encoded = cipher.encode(message)
    print(encoded)

if __name__ == "__main__":
    main()
