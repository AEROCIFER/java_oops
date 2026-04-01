import socket

def caesar_cipher(text, shift):
    result = ""
    for char in text:
        if char.isalpha():
            base = 'A' if char.isupper() else 'a'
            result += chr((ord(char) - ord(base) - shift) % 26 + ord(base))
        else:
            result += char
    return result

server_socket = socket.socket(socket.AF_INET, socket.SOCK_DGRAM)
server_socket.bind(("localhost", 8888))

print("UDP Server listening on port 8888...")

try:
    while True:
        data, client_address = server_socket.recvfrom(1024)
        data = data.decode()

        if data.lower() == 'quit':
            print("Client ended the chat.")
            break

        decrypted = caesar_cipher(data, 3)
        print(f"Client says (decrypted): {decrypted}")

        response = input("Reply (plain text or 'quit'): ")

        if response.lower() == 'quit':
            server_socket.sendto("quit".encode(), client_address)
            break

        encrypted_response = caesar_cipher(response, -3)
        server_socket.sendto(encrypted_response.encode(), client_address)

finally:
    server_socket.close()