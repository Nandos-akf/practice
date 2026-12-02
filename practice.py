def chat_response(user_input):
    user_input = user_input.lower()

    if "hi" in user_input or "hey" in user_input:
        return ("Hii what can i help you with? ")
    elif "budget" in user_input:
        return ("INFO ABOUT BUDGET")
    elif "forex" in user_input:
        return ("INFO ABOUT FOREX")
    elif "investment" in user_input:
        return "INFO ABOUT INVESTMENTS"
    else:
        return "Sorry I dont know about that yet"

while True:
    user_input = input("What can I help you with? : ")
    if user_input .lower() in ["exit", "quite"]:
        print("Goodbye, it was nice working with you.")
        break

    response = chat_response(user_input)
    print(f"chatbot: {response}")
