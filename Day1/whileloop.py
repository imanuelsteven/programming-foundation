while True :
    input_user = input("Y/N?: ").lower()
    if input_user in ['y', 'yes']:
        print("hello world")
        continue
    elif input_user in ['n', 'no']:
        print("good bye")
        break
