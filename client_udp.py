import socket

def caesar_cipher(text, shift):
    result = ""
    for char in text:
        if char.isalpha():
            base = 'A' if char.isupper() else 'a'
            result += chr((ord(char) - ord(base) + shift) % 26 + ord(base))
        else:
            result += char
    return result

client_socket = socket.socket(socket.AF_INET, socket.SOCK_DGRAM)

server_address = ("localhost", 8888)

try:
    while True:
        message = input("You: ")
        
        if message.lower() == 'quit':
            client_socket.sendto("quit".encode(), server_address)
            break

        encrypted_message = caesar_cipher(message, 3)
        client_socket.sendto(encrypted_message.encode(), server_address)

        data, _ = client_socket.recvfrom(1024)
        data = data.decode()

        if data.lower() == 'quit':
            print("Server ended the chat.")
            break

        decrypted_message = caesar_cipher(data, -3)
        print(f"Server: {decrypted_message}")

finally:
    client_socket.close()