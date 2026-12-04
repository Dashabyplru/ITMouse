import time
import sys

# Текст песни с приблизительными задержками (в секундах)
lyrics = [
    (2.5, "Diet Mountain Dew, baby, New York City"),
    (3.0, "Never was there ever a girl so pretty"),
    (2.5, "Do you think we'll be in love forever?"),
    (3.0, "Do you think we'll be in love?"),
    (2.5, "Diet Mountain Dew, baby, New York City"),
    (3.0, "Can we get it now low,down and gritty?"),
    (2.5, "Do you think we'll be in love forever?"),
    (3.0, "Do you think we'll be in love?"),
    #(3.5, "You're no good for me"),
    #(2.5, "But baby, I want you, I want you"),
    #(3.5, "You're no good for me"),
    #(3.0, "But baby, I want you, I want you"),
]

def print_lyrics():
    print("\n🎤 Lana Del Rey - Diet Mountain Dew (Lyrics) 🎶\n")
    time.sleep(0.5)  # Начальная пауза перед первым куплетом
    
    for delay, line in lyrics:
        print(f"🎶 {line}")
        time.sleep(delay)  # Задержка перед следующей строкой
    
    print("\n~ Конец песни ~")

if __name__ == "__main__":
    print_lyrics()
