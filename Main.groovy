package com.training_project

boolean run = true

while (run) {
println "Welcome in the 'BANK' cash machine."
println " "
println "1. Insert a bank card"
println "2. Leave cash machine"
println " "
println "Please choose an option."

Scanner scan= new Scanner(System.in);
int insertCardQuestion = scan.nextInt();
boolean running = true

    switch (insertCardQuestion) {
        case 1:
            int whatToDo = 0;
            while (running) {
                FileReader file = new FileReader("D:\\DEVELOPER_TOOLS\\PROJECTS\\Training_Project\\src\\com\\training_project\\Account_Balance.txt")
                Scanner readFile = new Scanner(file)
                int Balance = readFile.nextInt()

                println "Your account Balance is: " + Balance
                println " "
                println "What would you like to do? "
                println "1. Deposit money"
                println "2. Withdraw money"
                println "3. EXIT"

                Scanner scan1 = new Scanner(System.in);
                whatToDo = scan1.nextInt();

                switch (whatToDo) {
                    case 1:
                        println "What is the amount you would like to deposit?"
                        Scanner deposit = new Scanner(System.in);
                        int depositAmount = Balance + deposit.nextInt();

                        Writer writeToFile = new FileWriter("D:\\DEVELOPER_TOOLS\\PROJECTS\\Training_Project\\src\\com\\training_project\\Account_Balance.txt");
                        writeToFile.write(depositAmount + "")
                        writeToFile.close();
                        break;


                    case 2:
                        println "What is the amount you would like to withdraw?"
                        Scanner withdraw = new Scanner(System.in);
                        int withdrawAmount = Balance - withdraw.nextInt();

                        if (withdrawAmount < 0) {
                            println "There is not enough cash on the account."
                            println " "
                        } else {
                            Writer writeToFile = new FileWriter("D:\\DEVELOPER_TOOLS\\PROJECTS\\Training_Project\\src\\com\\training_project\\Account_Balance.txt");
                            writeToFile.write(withdrawAmount + "")
                            writeToFile.close();
                        }
                        break;
                    case 3:
                        println "Please take your card out. Byee."
                        running = false
                        return;

                    default:
                        println "You have chosen wrong option"
                        println " "

                }
            }
            break;
        case 2:
            println "Byee."
            running = false
            return;
        default:
            println "You have chosen wrong option"
            println " "

    }
}