/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package assignment;

import java.text.DecimalFormat;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Yong
 */
public class Asgm {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Person
        String name, DOB, telNo;
        // Address
        String unit, street, city, state, zip;
        // Account
        String username, password;
        // Member
        String memberID;
        // Staff
        String staffID, position;
        // Order
        String orderID, status;
        // OrderDetail
        String itemCode;
        int quantity;
        // MenuItem
        String description, category, term;
        int stock;
        double price;
        // Payment
        double amount;
        // Card
        String cardHolder, cardNumber, type;
        // Cash
        double cashTendered;

        // Driver
        char selStart, selLogin, selMember, selStaff, selProfile, selMenu, selPosition, selStatus;
        char selManageStaff, selManageMember, selManageOrder, selField, selCategory;
        char selPayment, selCart, selType, selSummary, selSalesReport;
        char regConf;
        boolean validInput = false;
        String[] cartRecords;
        String[] orderDetailsList;
        double subtotal;

        // Classes
        Utils utils = new Utils();
        Person person = new Person();
        Address address = new Address();
        Account account = new Account();
        Member member = new Member();
        Staff staff = new Staff();
        Order order = new Order();
        OrderDetail detail = new OrderDetail();
        MenuItem menu = new MenuItem();
        Card card = new Card();
        Cash cash = new Cash();
        Summary summary = new Summary();

        Address newAddress = new Address();
        Member newMember = new Member();
        Staff newStaff = new Staff();
        Person currentPerson = new Person();
        Member currentMember = new Member();
        Staff currentStaff = new Staff();
        MenuItem newMenuItem = new MenuItem();
        Card currentCard = new Card();
        Cash currentCash = new Cash();

        Scanner scanner = new Scanner(System.in);
        DecimalFormat decimalFormat = new DecimalFormat("#.00");

        System.out.println("                                                                                                          \n"
                + " _____                _____     _______    ______   ____________             _____       __     __        \n"
                + "|\\    \\             /      |_   \\      |  |      | /            \\       _____\\    \\     /  \\   /  \\       \n"
                + " \\\\    \\           /         \\   |     /  /     /||\\___/\\  \\\\___/|     /    / \\    |   /   /| |\\   \\      \n"
                + "  \\\\    \\         |     /\\    \\  |\\    \\  \\    |/  \\|____\\  \\___|/    |    |  /___/|  /   //   \\\\   \\     \n"
                + "   \\|    | ______ |    |  |    \\ \\ \\    \\ |    |         |  |      ____\\    \\ |   || /    \\_____/    \\    \n"
                + "    |    |/      \\|     \\/      \\ \\|     \\|    |    __  /   / __  /    /\\    \\|___|//    /\\_____/\\    \\   \n"
                + "    /            ||\\      /\\     \\ |\\         /|   /  \\/   /_/  ||    |/ \\    \\    /    //\\_____/\\\\    \\  \n"
                + "   /_____/\\_____/|| \\_____\\ \\_____\\| \\_______/ |  |____________/||\\____\\ /____/|  /____/ |       | \\____\\ \n"
                + "  |      | |    ||| |     | |     | \\ |     | /   |           | /| |   ||    | |  |    | |       | |    | \n"
                + "  |______|/|____|/ \\|_____|\\|_____|  \\|_____|/    |___________|/  \\|___||____|/   |____|/         \\|____| \n"
                + "                                                                                                          ");
        System.out.println("Welcome to Lavish");
        do {
            System.out.println("\n--- Start Menu ---");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choice > ");
            selStart = utils.nonEmptyInput().charAt(0);

            switch (selStart) {
                case '1':
                    System.out.println("\n--- Member Registration ---");
                    System.out.println("All fields are required to fill up.");

                    System.out.println("\n-Personal info-");
                    do {
                        System.out.print("Phone number: ");
                        telNo = scanner.nextLine();
                    } while (person.telNoVal(telNo) == false);

                    if (person.regPersonVal(telNo) == true) {
                        do {
                            System.out.print("Name: ");
                            name = scanner.nextLine();
                        } while (person.nameVal(name) == false);

                        do {
                            System.out.print("DOB: ");
                            DOB = scanner.nextLine();
                        } while (person.DOBVal(DOB) == false);

                        System.out.println("\n-Address section-");

                        System.out.print("Unit: ");
                        unit = scanner.nextLine();
                        while (unit.isEmpty()) {
                            System.out.println("*** Please enter something. ***\n");
                            System.out.print("Unit: ");
                            unit = scanner.nextLine();
                        }

                        System.out.print("Street: ");
                        street = scanner.nextLine();
                        while (street.isEmpty()) {
                            System.out.println("*** Please enter something. ***\n");
                            System.out.print("Street: ");
                            street = scanner.nextLine();
                        }

                        do {
                            System.out.print("City: ");
                            city = scanner.nextLine();
                        } while (address.cityVal(city) == false);

                        do {
                            System.out.print("State: ");
                            state = scanner.nextLine();
                        } while (address.stateVal(state) == false);

                        do {
                            System.out.print("Zip Code: ");
                            zip = scanner.nextLine();
                        } while (address.zipVal(zip) == false);

                        do {
                            System.out.print("\nConfirm your information? (Y/N) > ");
                            regConf = utils.nonEmptyInput().charAt(0);

                            switch (regConf) {
                                case 'Y':
                                case 'y':
                                    address = new Address(unit, street, city, state, zip);
                                    person = new Person(telNo, name, DOB, address);

                                    utils.store("person.txt", person);

                                    System.out.println("\n-Account section-");
                                    do {
                                        System.out.print("Username: ");
                                        username = scanner.nextLine();
                                    } while (member.usernameVal(username) == false);

                                    do {
                                        System.out.print("Password: ");
                                        password = scanner.nextLine();
                                    } while (member.passwordVal(password) == false);

                                    member = new Member(telNo, username, password);
                                    utils.store("member.txt", member);
                                    System.out.println("\nRegistered successfully.");

                                case 'N':
                                case 'n':
                                    break;

                                default:
                                    System.out.println("\n*** Invalid input. Enter 'Y' for yes or 'N' for no. ***");
                                    regConf = 0;
                                    break;
                            }
                        } while (regConf == 0);
                    } else {
                        System.out.println("Phone number exists.");
                        do {
                            System.out.print("\nConfirm create a new account? (Y/N) > ");
                            regConf = utils.nonEmptyInput().charAt(0);

                            switch (regConf) {
                                case 'Y':
                                case 'y':
                                    System.out.println("\n-Account section-");
                                    do {
                                        System.out.print("Username: ");
                                        username = scanner.nextLine();
                                    } while (member.usernameVal(username) == false);

                                    do {
                                        System.out.print("Password: ");
                                        password = scanner.nextLine();
                                    } while (member.passwordVal(password) == false);

                                    member = new Member(telNo, username, password);
                                    utils.store("member.txt", member);
                                    System.out.println("\nRegister successfully.");

                                case 'N':
                                case 'n':
                                    break;

                                default:
                                    System.out.println("\n*** Invalid input. Enter 'Y' for yes or 'N' for no. ***");
                                    regConf = 0;
                                    break;
                            }
                        } while (regConf == 0);
                    }
                    break;

                case '2':
                    do {
                        System.out.println("\n--- Login ---");
                        System.out.println("1. Member");
                        System.out.println("2. Staff");
                        System.out.println("3. Back");
                        System.out.print("Choice > ");
                        selLogin = utils.nonEmptyInput().charAt(0);
                        switch (selLogin) {
                            case '1':
                                System.out.print("Username: ");
                                username = scanner.nextLine();
                                while (username.isEmpty()) {
                                    System.out.println("*** Please enter something. ***\n");
                                    System.out.print("Username: ");
                                    username = scanner.nextLine();
                                }

                                System.out.print("Password: ");
                                password = scanner.nextLine();
                                while (password.isEmpty()) {
                                    System.out.println("*** Please enter something. ***\n");
                                    System.out.print("Password: ");
                                    password = scanner.nextLine();
                                }

                                if (currentMember.loginMemberVal(username, password) == false) {
                                    selLogin = 0;
                                    break;
                                } else {
                                    System.out.println("Login successfully.\n");
                                    System.out.println("Welcome back, " + currentMember.getUsername() + ".");
                                }

                                do {
                                    // member validation
                                    System.out.println("\n--- Member Portal ---");
                                    System.out.println("1. Profile");
                                    System.out.println("2. Menu");
                                    System.out.println("3. Order");
                                    System.out.println("4. History");
                                    System.out.println("5. Logout");
                                    System.out.print("Choice > ");
                                    selMember = utils.nonEmptyInput().charAt(0);

                                    switch (selMember) {
                                        case '1':
                                            do {
                                                System.out.println("\n--- Profile ---");
                                                currentMember.profileMember(currentMember.getMemberID());
                                                System.out.println("");
                                                person.profilePersonal(currentMember.getTelNo());
                                                System.out.println("");
                                                System.out.println("Field to edit: ");
                                                System.out.println("1. Username");
                                                System.out.println("2. Password");
                                                System.out.println("3. Name");
                                                System.out.println("4. Address");
                                                System.out.println("5. Back");
                                                System.out.print("Choice > ");
                                                selProfile = utils.nonEmptyInput().charAt(0);

                                                switch (selProfile) {
                                                    case '1':
                                                        do {
                                                            System.out.print("New username: ");
                                                            username = scanner.nextLine();
                                                        } while (member.usernameVal(username) == false);
                                                        member.editMember(currentMember.getMemberID(), "username", username);
                                                        break;

                                                    case '2':
                                                        do {
                                                            System.out.print("New password: ");
                                                            password = scanner.nextLine();
                                                        } while (account.passwordVal(password) == false);
                                                        member.editMember(currentMember.getMemberID(), "password", password);
                                                        break;

                                                    case '3':
                                                        do {
                                                            System.out.print("New name: ");
                                                            name = scanner.nextLine();
                                                        } while (person.nameVal(name) == false);
                                                        person.newPersonal(currentMember.getTelNo(), "name", name);
                                                        break;

                                                    case '4':
                                                        System.out.println("\n--- New address section ---");
                                                        System.out.print("Unit: ");
                                                        unit = scanner.nextLine();
                                                        while (unit.isEmpty()) {
                                                            System.out.println("*** Please enter something. ***\n");
                                                            System.out.print("Unit: ");
                                                            unit = scanner.nextLine();
                                                        }

                                                        System.out.print("Street: ");
                                                        street = scanner.nextLine();
                                                        while (street.isEmpty()) {
                                                            System.out.println("*** Please enter something. ***\n");
                                                            System.out.print("Street: ");
                                                            street = scanner.nextLine();
                                                        }

                                                        do {
                                                            System.out.print("City: ");
                                                            city = scanner.nextLine();
                                                        } while (address.cityVal(city) == false);

                                                        do {
                                                            System.out.print("State: ");
                                                            state = scanner.nextLine();
                                                        } while (address.stateVal(state) == false);

                                                        do {
                                                            System.out.print("Zip Code: ");
                                                            zip = scanner.nextLine();
                                                        } while (address.zipVal(zip) == false);

                                                        newAddress = new Address(unit, street, city, state, zip);
                                                        person.newPersonal(currentMember.getTelNo(), "address", newAddress.toString());
                                                        break;

                                                    case '5':
                                                        break;

                                                    default:
                                                        System.out.println("\n*** Please enter 1-5 only. ***");
                                                        break;
                                                }
                                            } while (selProfile != '5');
                                            break;

                                        case '2':
                                            // display menu and search item
                                            do {
                                                System.out.println("\n--- Menu ---");
                                                menu.displayMenu(member);
                                                System.out.println("");
                                                System.out.println("1. Search");
                                                System.out.println("2. Back");
                                                System.out.print("Choice > ");
                                                selMenu = utils.nonEmptyInput().charAt(0);

                                                switch (selMenu) {
                                                    case '1':
                                                        System.out.println("\n--- Search ---");
                                                        System.out.print("Term: ");
                                                        term = scanner.nextLine();
                                                        while (term.isEmpty()) {
                                                            System.out.println("*** Please enter something. ***\n");
                                                            System.out.print("Term: ");
                                                            term = scanner.nextLine();
                                                        }

                                                        System.out.println("\n--- Search result ---");
                                                        menu.searchMenu(term, member);
                                                        utils.pressEnter();
                                                        selMenu = '2';
                                                        break;

                                                    case '2':
                                                        break;

                                                    default:
                                                        System.out.println("\n*** Please select 1 or 2 only. ***");
                                                        break;

                                                }
                                            } while (selMenu != '2');
                                            break;

                                        case '3':
                                            // make order and payment
                                            order.createOrder(currentMember.getMemberID());
                                            orderID = order.getLatestID();

                                            do {
                                                System.out.println("\n--- Cart ---");
                                                cartRecords = order.storeCart(orderID);
                                                subtotal = order.calcSubtotal(cartRecords);
                                                order.displayCart(cartRecords, subtotal);
                                                System.out.println("1. Edit Cart");
                                                System.out.println("2. Delete Item");
                                                System.out.println("3. Cancel Order");
                                                System.out.println("4. Confirm Order");
                                                System.out.print("Enter choice : ");
                                                selCart = utils.nonEmptyInput().charAt(0);
                                                switch (selCart) {
                                                    case '1':
                                                        // continue order
                                                        System.out.println("\n--- Menu ---");
                                                        menu.displayMenu(currentMember);

                                                        do {
                                                            System.out.print("Enter Item : ");
                                                            itemCode = scanner.nextLine();
                                                        } while (detail.itemCodeVal(itemCode) == false);

                                                        do {
                                                            do {
                                                                try {
                                                                    System.out.print("Quantity: ");
                                                                    quantity = scanner.nextInt();
                                                                    scanner.nextLine();
                                                                    validInput = true; // If no exception is thrown, input is valid
                                                                } catch (InputMismatchException e) {
                                                                    quantity = 0;
                                                                    scanner.nextLine();
                                                                    validInput = false;
                                                                    System.out.println("\n*** Invalid quantity. Please enter an integer. ***");
                                                                }
                                                            } while (validInput == false);
                                                        } while (detail.stockVal(quantity) == false);
                                                        detail.updateDetails(orderID, itemCode, quantity);
                                                        selCart = 0;
                                                        break;

                                                    case '2':
                                                        // delete item
                                                        do {
                                                            System.out.print("Enter Item : ");
                                                            itemCode = scanner.nextLine();
                                                        } while (detail.itemCodeVal(itemCode) == false);

                                                        detail.updateDetails(orderID, itemCode, 0);
                                                        selCart = 0;
                                                        break;

                                                    case '3':
                                                        // cancel order
                                                        order.editOrderStatus(orderID, "Cancelled");
                                                        orderDetailsList = order.getLatestDetails();
                                                        detail.cancelQty(orderDetailsList);
                                                        break;

                                                    case '4':
                                                        // payment
                                                        cartRecords = order.storeCart(orderID);
                                                        subtotal = order.calcSubtotal(cartRecords);
                                                        if (subtotal > 0) {
                                                            do {
                                                                System.out.println("\n--- Payment Portal ---");
                                                                System.out.println("1. Pay By Card");
                                                                System.out.println("2. Pay By Cash");
                                                                System.out.print("Enter choice : ");
                                                                selPayment = utils.nonEmptyInput().charAt(0);
                                                                switch (selPayment) {
                                                                    case '1':

                                                                        do {
                                                                            System.out.print("Enter card number : ");
                                                                            cardNumber = scanner.nextLine();
                                                                        } while (card.cardNoVal(cardNumber) == false);

                                                                        do {
                                                                            System.out.print("Enter card holder name : ");
                                                                            cardHolder = scanner.nextLine();
                                                                        } while ((card.cardHolderVal(cardHolder)) == false);

                                                                        do {
                                                                            System.out.println("Type: ");
                                                                            System.out.println("1. Debit");
                                                                            System.out.println("2. Credit");
                                                                            System.out.print("Enter choice : ");
                                                                            selType = utils.nonEmptyInput().charAt(0);

                                                                            switch (selType) {
                                                                                case '1':
                                                                                    type = "Debit";
                                                                                    break;
                                                                                case '2':
                                                                                    type = "Credit";
                                                                                    break;
                                                                                default:
                                                                                    System.out.println("\n*** Please select 1 or 2 only. ***");
                                                                                    type = null;
                                                                                    selType = 0;
                                                                                    break;
                                                                            }
                                                                        } while (selType == 0);

                                                                        card.processPayment(orderID, "header");
                                                                        cartRecords = order.storeCart(orderID);
                                                                        subtotal = order.calcSubtotal(cartRecords);
                                                                        order.displayCart(cartRecords, subtotal);
                                                                        currentCard = new Card(cardHolder, cardNumber, type, orderID, (subtotal * 1.06));
                                                                        currentCard.processPayment(orderID, "footer");
                                                                        utils.pressEnter();
                                                                        utils.store("payment.txt", currentCard);

                                                                        menu.deductStock(orderID);
                                                                        break;

                                                                    case '2':
                                                                        cartRecords = order.storeCart(orderID);
                                                                        subtotal = order.calcSubtotal(cartRecords);

                                                                        do {
                                                                            do {
                                                                                try {
                                                                                    System.out.print("Cash tendered: "); // cash tendered enter must be greater than total
                                                                                    cashTendered = scanner.nextDouble();
                                                                                    scanner.nextLine();
                                                                                    validInput = true;
                                                                                } catch (InputMismatchException e) {
                                                                                    cashTendered = 0;
                                                                                    scanner.nextLine();
                                                                                    validInput = false;
                                                                                    System.out.println("\n*** Invalid cash tendered. Please enter an integers or decimals. ***");
                                                                                }
                                                                            } while (validInput == false);
                                                                        } while (cash.cashTenderedVal(cashTendered, subtotal * 1.06) == false);

                                                                        cash.processPayment(orderID, "header");
                                                                        order.displayCart(cartRecords, subtotal);
                                                                        currentCash = new Cash(cashTendered, orderID, (subtotal * 1.06));
                                                                        currentCash.processPayment(orderID, "footer");
                                                                        utils.pressEnter();
                                                                        utils.store("payment.txt", currentCash);

                                                                        menu.deductStock(orderID);
                                                                        break;

                                                                    default:
                                                                        selPayment = 0;
                                                                        System.out.println("\n*** Please enter 1 or 2 only. ***");
                                                                        break;
                                                                }
                                                            } while (selPayment == 0);
                                                        } else {
                                                            System.out.println("\n*** Cannot submit empty cart. ***");
                                                            selCart = 0;
                                                        }
                                                        break;

                                                    default:
                                                        System.out.println("\n*** Please select 1-4 only. ***");
                                                        selCart = 0;
                                                        break;
                                                }
                                            } while (selCart == 0);
                                            break;

                                        case '4':
                                            // history
                                            String selOrderId;
                                            System.out.println("\n---OrderID History---");
                                            System.out.println("======================");
                                            String[] orderIdHistory = order.orderIdHistory(currentMember.getMemberID());

                                            for (int i = 0; i < orderIdHistory.length; i++) {
                                                System.out.println((i + 1) + ". " + orderIdHistory[i]);
                                            }

                                            if (orderIdHistory.length > 0) {
                                                do {
                                                    System.out.print("Enter Order ID : ");
                                                    selOrderId = scanner.nextLine();
                                                } while (order.orderIdHistoryVal(orderIdHistory, selOrderId) == false);
                                                order.orderHistory(selOrderId);
                                            } else {
                                                System.out.println("\n*** No Order History Found ***");
                                            }
                                            break;

                                        case '5':
                                            //logout
                                            selLogin = '3';
                                            break;

                                        default:
                                            System.out.println("\n*** Please enter 1-5 only. ***");
                                            break;
                                    }
                                } while (selMember != '5');
                                break;

                            case '2':
                                System.out.print("Username: ");
                                username = scanner.nextLine();
                                while (username.isEmpty()) {
                                    System.out.println("*** Please enter something. ***\n");
                                    System.out.print("Username: ");
                                    username = scanner.nextLine();
                                }

                                System.out.print("Password: ");
                                password = scanner.nextLine();
                                while (password.isEmpty()) {
                                    System.out.println("*** Please enter something. ***\n");
                                    System.out.print("Password: ");
                                    password = scanner.nextLine();
                                }

                                if (currentStaff.loginStaffVal(username, password) == false) {
                                    selLogin = 0;
                                    break;
                                } else {
                                    System.out.println("Login successfully.\n");
                                    System.out.println("Welcome back, " + username + ".");
                                }

                                if (currentStaff.getPosition().equals("Manager") == true) {
                                    do {
                                        System.out.println("\n--- Management Portal ---");
                                        System.out.println("1. Profile");
                                        System.out.println("2. Staff");
                                        System.out.println("3. Member");
                                        System.out.println("4. Menu");
                                        System.out.println("5. Sales");
                                        System.out.println("6. Summary");
                                        System.out.println("7. Logout");
                                        System.out.print("Choice > ");
                                        selStaff = utils.nonEmptyInput().charAt(0);

                                        switch (selStaff) {
                                            case '1':
                                                // Profile
                                                do {
                                                    System.out.println("\n--- Profile ---");
                                                    currentStaff.profileStaff(currentStaff.getStaffID());
                                                    System.out.println("");
                                                    currentPerson.profilePersonal(currentStaff.getTelNo());
                                                    System.out.println("");
                                                    System.out.println("Field to edit: ");
                                                    System.out.println("1. Username");
                                                    System.out.println("2. Password");
                                                    System.out.println("3. Name");
                                                    System.out.println("4. Address");
                                                    System.out.println("5. Back");
                                                    System.out.print("Choice > ");
                                                    selProfile = utils.nonEmptyInput().charAt(0);

                                                    switch (selProfile) {
                                                        case '1':
                                                            do {
                                                                System.out.print("New username: ");
                                                                username = scanner.nextLine();
                                                            } while (staff.usernameVal(username) == false);
                                                            currentStaff.editStaff(currentStaff.getStaffID(), "username", username);
                                                            selProfile = 0;
                                                            break;

                                                        case '2':
                                                            do {
                                                                System.out.print("New password: ");
                                                                password = scanner.nextLine();
                                                            } while (account.passwordVal(password) == false);
                                                            currentStaff.editStaff(currentStaff.getStaffID(), "password", password);
                                                            break;

                                                        case '3':
                                                            do {
                                                                System.out.print("New name: ");
                                                                name = scanner.nextLine();
                                                            } while (account.passwordVal(password) == false);
                                                            person.newPersonal(currentStaff.getTelNo(), "name", name);
                                                            break;

                                                        case '4':
                                                            System.out.println("\n--- New address section ---");
                                                            System.out.print("Unit: ");
                                                            unit = scanner.nextLine();
                                                            while (unit.isEmpty()) {
                                                                System.out.println("*** Please enter something. ***\n");
                                                                System.out.print("Unit: ");
                                                                unit = scanner.nextLine();
                                                            }

                                                            System.out.print("Street: ");
                                                            street = scanner.nextLine();
                                                            while (street.isEmpty()) {
                                                                System.out.println("*** Please enter something. ***\n");
                                                                System.out.print("Street: ");
                                                                street = scanner.nextLine();
                                                            }

                                                            do {
                                                                System.out.print("City: ");
                                                                city = scanner.nextLine();
                                                            } while (address.cityVal(city) == false);

                                                            do {
                                                                System.out.print("State: ");
                                                                state = scanner.nextLine();
                                                            } while (address.stateVal(state) == false);

                                                            do {
                                                                System.out.print("Zip Code: ");
                                                                zip = scanner.nextLine();
                                                            } while (address.zipVal(zip) == false);

                                                            newAddress = new Address(unit, street, city, state, zip);
                                                            person.newPersonal(currentStaff.getTelNo(), "address", newAddress.toString());
                                                            break;

                                                        case '5':
                                                            break;

                                                        default:
                                                            System.out.println("\n*** Please enter 1-5 only. ***");
                                                            break;
                                                    }
                                                } while (selProfile != '5');
                                                break;
                                            case '2':
                                                // Staff
                                                do {
                                                    System.out.println("\n--- Staff Management Portal ---");
                                                    staff.readStaff();
                                                    System.out.println("");
                                                    System.out.println("1. Create new staff");
                                                    System.out.println("2. Edit staff");
                                                    System.out.println("3. Staff activation");
                                                    System.out.println("4. Back");
                                                    System.out.print("Choice > ");
                                                    selManageStaff = utils.nonEmptyInput().charAt(0);

                                                    switch (selManageStaff) {
                                                        case '1':
                                                            // create new staff
                                                            System.out.println("\n--- Create new staff ---");
                                                            System.out.println("All fields are required to fill up.");
                                                            System.out.println("\n-Personal info-");

                                                            do {
                                                                System.out.print("Phone number: ");
                                                                telNo = scanner.nextLine();
                                                            } while (person.telNoVal(telNo) == false);

                                                            if (person.regPersonVal(telNo) == true) {
                                                                do {
                                                                    System.out.print("Name: ");
                                                                    name = scanner.nextLine();
                                                                } while (person.nameVal(name) == false);

                                                                do {
                                                                    System.out.print("DOB: ");
                                                                    DOB = scanner.nextLine();
                                                                } while (person.DOBVal(DOB) == false);

                                                                System.out.println("\n-Address section-");

                                                                System.out.print("Unit: ");
                                                                unit = scanner.nextLine();
                                                                while (unit.isEmpty()) {
                                                                    System.out.println("*** Please enter something. ***\n");
                                                                    System.out.print("Unit: ");
                                                                    unit = scanner.nextLine();
                                                                }

                                                                System.out.print("Street: ");
                                                                street = scanner.nextLine();
                                                                while (street.isEmpty()) {
                                                                    System.out.println("*** Please enter something. ***\n");
                                                                    System.out.print("Street: ");
                                                                    street = scanner.nextLine();
                                                                }

                                                                do {
                                                                    System.out.print("City: ");
                                                                    city = scanner.nextLine();
                                                                } while (address.cityVal(city) == false);

                                                                do {
                                                                    System.out.print("State: ");
                                                                    state = scanner.nextLine();
                                                                } while (address.stateVal(state) == false);

                                                                do {
                                                                    System.out.print("Zip Code: ");
                                                                    zip = scanner.nextLine();
                                                                } while (address.zipVal(zip) == false);

                                                                do {
                                                                    System.out.print("Confirm your information? (Y/N) > ");
                                                                    regConf = utils.nonEmptyInput().charAt(0);

                                                                    switch (regConf) {
                                                                        case 'Y':
                                                                        case 'y':
                                                                            newAddress = new Address(unit, street, city, state, zip);
                                                                            Person newPerson = new Person(telNo, name, DOB, newAddress);

                                                                            utils.store("person.txt", newPerson);

                                                                            System.out.println("-Account section-");
                                                                            do {
                                                                                System.out.print("Username: ");
                                                                                username = scanner.nextLine();
                                                                            } while (staff.usernameVal(username) == false);

                                                                            do {
                                                                                System.out.print("Password: ");
                                                                                password = scanner.nextLine();
                                                                            } while (account.passwordVal(password) == false);

                                                                            do {
                                                                                System.out.println("Position: ");
                                                                                System.out.println("1. Manager");
                                                                                System.out.println("2. Staff");
                                                                                System.out.print("Choice > ");
                                                                                selPosition = utils.nonEmptyInput().charAt(0);
                                                                                switch (selPosition) {
                                                                                    case '1':
                                                                                        position = "Manager";
                                                                                        break;
                                                                                    case '2':
                                                                                        position = "Staff";
                                                                                        break;
                                                                                    default:
                                                                                        System.out.println("Please enter 1 or 2.");
                                                                                        position = null;
                                                                                        selPosition = 0;
                                                                                        break;
                                                                                }
                                                                            } while (selPosition == 0);

                                                                            newStaff = new Staff(position, telNo, username, password);
                                                                            utils.store("staff.txt", newStaff);
                                                                            System.out.println(newStaff.getPosition() + " " + newStaff.getStaffID() + " created successfully.");
                                                                            break;

                                                                        case 'N':
                                                                        case 'n':
                                                                            break;

                                                                        default:
                                                                            System.out.println("\n*** Invalid input. Enter 'Y' for yes or 'N' for no. ***");
                                                                            regConf = 0;
                                                                            break;
                                                                    }
                                                                } while (regConf == 0);
                                                            } else {
                                                                do {
                                                                    System.out.println("Phone number exists.");
                                                                    System.out.print("Confirm create a new account? (Y/N) > ");
                                                                    regConf = utils.nonEmptyInput().charAt(0);

                                                                    switch (regConf) {
                                                                        case 'Y':
                                                                        case 'y':
                                                                            System.out.println("\n-Account section-");
                                                                            do {
                                                                                System.out.print("Username: ");
                                                                                username = scanner.nextLine();
                                                                            } while (staff.usernameVal(username) == false);

                                                                            do {
                                                                                System.out.print("Password: ");
                                                                                password = scanner.nextLine();
                                                                            } while (account.passwordVal(password) == false);

                                                                            do {
                                                                                System.out.println("Position: ");
                                                                                System.out.println("1. Manager");
                                                                                System.out.println("2. Staff");
                                                                                System.out.print("Choice > ");
                                                                                selPosition = utils.nonEmptyInput().charAt(0);
                                                                                switch (selPosition) {
                                                                                    case '1':
                                                                                        position = "Manager";
                                                                                        break;
                                                                                    case '2':
                                                                                        position = "Staff";
                                                                                        break;
                                                                                    default:
                                                                                        System.out.println("\n*** Please enter 1 or 2. ***");
                                                                                        position = null;
                                                                                        selPosition = 0;
                                                                                        break;
                                                                                }
                                                                            } while (selPosition == 0);

                                                                            newStaff = new Staff(position, telNo, username, password);
                                                                            utils.store("staff.txt", newStaff);
                                                                            System.out.println(newStaff.getPosition() + " " + newStaff.getStaffID() + " created successfully.");
                                                                            break;

                                                                        case 'N':
                                                                        case 'n':
                                                                            break;

                                                                        default:
                                                                            regConf = 0;
                                                                            break;
                                                                    }
                                                                } while (regConf == 0);
                                                            }
                                                            break;

                                                        case '2':
                                                            // edit staff
                                                            System.out.print("Enter staff ID to edit: ");
                                                            staffID = scanner.nextLine();
                                                            staff.setStaffID(staffID);

                                                            if (account.findID(staff) == false) {
                                                                System.out.println("\n*** Staff ID not found. ***");
                                                                break;
                                                            }

                                                            do {
                                                                System.out.println("Field to edit: ");
                                                                System.out.println("1. Position");
                                                                System.out.println("2. Username");
                                                                System.out.println("3. Password");
                                                                System.out.println("4. Back");
                                                                System.out.print("Choice > ");
                                                                selField = utils.nonEmptyInput().charAt(0);

                                                                switch (selField) {
                                                                    case '1':
                                                                        // edit position
                                                                        do {
                                                                            System.out.println("\nNew position: ");
                                                                            System.out.println("1. Manager");
                                                                            System.out.println("2. Staff");
                                                                            System.out.print("Choice > ");
                                                                            selPosition = utils.nonEmptyInput().charAt(0);
                                                                            switch (selPosition) {
                                                                                case '1':
                                                                                    position = "Manager";
                                                                                    break;
                                                                                case '2':
                                                                                    position = "Staff";
                                                                                    break;
                                                                                default:
                                                                                    System.out.println("\n*** Please enter 1 or 2. ***");
                                                                                    position = null;
                                                                                    selPosition = 0;
                                                                                    break;
                                                                            }
                                                                        } while (selPosition == 0);

                                                                        staff.editStaff(staffID, "position", position);
                                                                        selField = '4';
                                                                        break;

                                                                    case '2':
                                                                        // edit username
                                                                        do {
                                                                            System.out.print("New username: ");
                                                                            username = scanner.nextLine();
                                                                        } while (staff.usernameVal(username) == false);
                                                                        staff.editStaff(staffID, "username", username);
                                                                        staff.editStaff(staff.getStaffID(), "password", password);
                                                                        selField = '4';
                                                                        break;

                                                                    case '3':
                                                                        // edit password
                                                                        do {
                                                                            System.out.print("New password: ");
                                                                            password = scanner.nextLine();
                                                                        } while (account.passwordVal(password) == false);
                                                                        staff.editStaff(staffID, "password", password);
                                                                        selField = '4';
                                                                        break;

                                                                    case '4':
                                                                        // back
                                                                        break;

                                                                    default:
                                                                        System.out.println("\n*** Please enter 1-4 only. ***");
                                                                        break;
                                                                }
                                                            } while (selField != '4');
                                                            break;

                                                        case '3':
                                                            // staff activation
                                                            System.out.print("Enter staff ID to edit: ");
                                                            staffID = scanner.nextLine();
                                                            staff.setStaffID(staffID);

                                                            if (account.findID(staff) == false) {
                                                                System.out.println("\n*** Staff ID not found. ***");
                                                                break;
                                                            }

                                                            do {
                                                                System.out.println("\nStatus: ");
                                                                System.out.println("1. Active");
                                                                System.out.println("2. Disable");
                                                                System.out.println("3. Back");
                                                                System.out.print("Choice > ");
                                                                selField = utils.nonEmptyInput().charAt(0);

                                                                switch (selField) {
                                                                    case '1':
                                                                        // activate
                                                                        staff.editStaff(staffID, "status", "Active");
                                                                        selField = '3';
                                                                        break;

                                                                    case '2':
                                                                        // deactive
                                                                        staff.editStaff(staffID, "status", "Disabled");
                                                                        selField = '3';
                                                                        break;

                                                                    case '3':
                                                                        // back
                                                                        break;

                                                                    default:
                                                                        System.out.println("\n*** Please enter 1-3 only. ***");
                                                                        break;
                                                                }
                                                            } while (selField != '3');
                                                            break;

                                                        case '4':
                                                            // logout
                                                            break;
                                                        default:
                                                            System.out.println("\n*** Please enter 1-4 only. ***");
                                                            break;
                                                    }
                                                } while (selManageStaff != '4');
                                                break;

                                            case '3':
                                                do {
                                                    System.out.println("\n--- Member Management Portal ---");
                                                    member.readMember();
                                                    System.out.println("");
                                                    System.out.println("1. Create new member");
                                                    System.out.println("2. Edit member");
                                                    System.out.println("3. Member activation");
                                                    System.out.println("4. Back");
                                                    System.out.print("Choice > ");
                                                    selManageMember = utils.nonEmptyInput().charAt(0);

                                                    switch (selManageMember) {
                                                        case '1':
                                                            // create new member
                                                            System.out.println("\n--- Create new member ---");
                                                            System.out.println("All fields are required to fill up.");
                                                            System.out.println("\n-Personal info-");

                                                            do {
                                                                System.out.print("Phone number: ");
                                                                telNo = scanner.nextLine();
                                                            } while (person.telNoVal(telNo) == false);

                                                            if (person.regPersonVal(telNo) == true) {
                                                                do {
                                                                    System.out.print("Name: ");
                                                                    name = scanner.nextLine();
                                                                } while (person.nameVal(name) == false);

                                                                do {
                                                                    System.out.print("DOB: ");
                                                                    DOB = scanner.nextLine();
                                                                } while (person.DOBVal(DOB) == false);

                                                                System.out.println("\n-Address section-");

                                                                System.out.print("Unit: ");
                                                                unit = scanner.nextLine();
                                                                while (unit.isEmpty()) {
                                                                    System.out.println("*** Please enter something. ***\n");
                                                                    System.out.print("Unit: ");
                                                                    unit = scanner.nextLine();
                                                                }

                                                                System.out.print("Street: ");
                                                                street = scanner.nextLine();
                                                                while (street.isEmpty()) {
                                                                    System.out.println("*** Please enter something. ***\n");
                                                                    System.out.print("Street: ");
                                                                    street = scanner.nextLine();
                                                                }

                                                                do {
                                                                    System.out.print("City: ");
                                                                    city = scanner.nextLine();
                                                                } while (address.cityVal(city) == false);

                                                                do {
                                                                    System.out.print("State: ");
                                                                    state = scanner.nextLine();
                                                                } while (address.stateVal(state) == false);

                                                                do {
                                                                    System.out.print("Zip Code: ");
                                                                    zip = scanner.nextLine();
                                                                } while (address.zipVal(zip) == false);

                                                                do {
                                                                    System.out.print("\nConfirm your information? (Y/N) > ");
                                                                    regConf = utils.nonEmptyInput().charAt(0);

                                                                    switch (regConf) {
                                                                        case 'Y':
                                                                        case 'y':
                                                                            newAddress = new Address(unit, street, city, state, zip);
                                                                            Person newPerson = new Person(telNo, name, DOB, newAddress);

                                                                            utils.store("person.txt", newPerson);

                                                                            System.out.println("\n-Account section-");
                                                                            do {
                                                                                System.out.print("Username: ");
                                                                                username = scanner.nextLine();
                                                                            } while (member.usernameVal(username) == false);

                                                                            do {
                                                                                System.out.print("Password: ");
                                                                                password = scanner.nextLine();
                                                                            } while (account.passwordVal(password) == false);

                                                                            newMember = new Member(telNo, username, password);
                                                                            utils.store("member.txt", newMember);
                                                                            System.out.println("\nMember " + newMember.getMemberID() + " created successfully.");
                                                                            break;

                                                                        case 'N':
                                                                        case 'n':
                                                                            break;

                                                                        default:
                                                                            System.out.println("\n*** Invalid input. Enter 'Y' for yes or 'N' for no. ***");
                                                                            regConf = 0;
                                                                            break;
                                                                    }
                                                                } while (regConf == 0);
                                                            } else {
                                                                do {
                                                                    System.out.println("Phone number exists.");
                                                                    System.out.print("\nConfirm create a new account? (Y/N) > ");
                                                                    regConf = utils.nonEmptyInput().charAt(0);

                                                                    switch (regConf) {
                                                                        case 'Y':
                                                                        case 'y':
                                                                            System.out.println("\n-Account section-");
                                                                            do {
                                                                                System.out.print("Username: ");
                                                                                username = scanner.nextLine();
                                                                            } while (member.usernameVal(username) == false);

                                                                            do {
                                                                                System.out.print("Password: ");
                                                                                password = scanner.nextLine();
                                                                            } while (account.passwordVal(password) == false);

                                                                            newMember = new Member(telNo, username, password);
                                                                            utils.store("member.txt", newMember);
                                                                            System.out.println("\nMember " + newMember.getMemberID() + " created successfully.");
                                                                            break;

                                                                        case 'N':
                                                                        case 'n':
                                                                            break;

                                                                        default:
                                                                            regConf = 0;
                                                                            break;
                                                                    }
                                                                } while (regConf == 0);
                                                            }
                                                            break;

                                                        case '2':
                                                            // edit member
                                                            System.out.print("Enter member ID to edit: ");
                                                            memberID = scanner.nextLine();
                                                            member.setMemberID(memberID);

                                                            if (account.findID(member) == false) {
                                                                System.out.println("\n*** Member ID not found. ***");
                                                                break;
                                                            }

                                                            do {
                                                                System.out.println("\nField to edit: ");
                                                                System.out.println("1. Username");
                                                                System.out.println("2. Password");
                                                                System.out.println("3. Back");
                                                                System.out.print("Choice > ");
                                                                selField = utils.nonEmptyInput().charAt(0);

                                                                switch (selField) {
                                                                    case '1':
                                                                        // edit username
                                                                        do {
                                                                            System.out.print("New username: ");
                                                                            username = scanner.nextLine();
                                                                        } while (staff.usernameVal(username) == false);
                                                                        member.editMember(memberID, "username", username);
                                                                        selField = '3';
                                                                        break;

                                                                    case '2':
                                                                        // edit password
                                                                        do {
                                                                            System.out.print("New password: ");
                                                                            password = scanner.nextLine();
                                                                        } while (account.passwordVal(password) == false);
                                                                        member.editMember(memberID, "password", password);
                                                                        selField = '3';
                                                                        break;

                                                                    case '3':
                                                                        // back
                                                                        break;

                                                                    default:
                                                                        System.out.println("\n*** Please enter 1-3 only. ***");
                                                                        break;
                                                                }
                                                            } while (selField != '3');
                                                            break;

                                                        case '3':
                                                            // staff activation
                                                            System.out.print("Enter member ID to edit: ");
                                                            memberID = scanner.nextLine();
                                                            member.setMemberID(memberID);

                                                            if (account.findID(member) == false) {
                                                                System.out.println("\n*** Member ID not found. ***");
                                                                break;
                                                            }

                                                            do {
                                                                System.out.println("Status: ");
                                                                System.out.println("1. Active");
                                                                System.out.println("2. Disable");
                                                                System.out.println("3. Back");
                                                                System.out.print("Choice > ");
                                                                selField = utils.nonEmptyInput().charAt(0);

                                                                switch (selField) {
                                                                    case '1':
                                                                        // activate
                                                                        member.editMember(memberID, "status", "Active");
                                                                        selField = '3';
                                                                        break;

                                                                    case '2':
                                                                        // deactive
                                                                        member.editMember(memberID, "status", "Disabled");
                                                                        selField = '3';
                                                                        break;

                                                                    case '3':
                                                                        // back
                                                                        break;

                                                                    default:
                                                                        System.out.println("\n*** Please enter 1-3 only. ***");
                                                                        break;
                                                                }
                                                            } while (selField != '3');
                                                            break;
                                                        case '4':
                                                            // logout
                                                            break;
                                                        default:
                                                            System.out.println("\n*** Please enter 1-4 only. ***");
                                                            break;
                                                    }
                                                } while (selManageMember != '4');
                                                break;

                                            case '4':
                                                do {
                                                    System.out.println("\n--- Menu Portal ---");
                                                    menu.displayMenu(staff);
                                                    System.out.println("");
                                                    System.out.println("1. Create");
                                                    System.out.println("2. Edit");
                                                    System.out.println("3. Search");
                                                    System.out.println("4. Back");
                                                    System.out.print("Choice > ");
                                                    selMenu = utils.nonEmptyInput().charAt(0);

                                                    switch (selMenu) {
                                                        case '1':
                                                            // create new menu
                                                            System.out.println("\n--- New menu item ---");
                                                            do {
                                                                System.out.print("Description: ");
                                                                description = scanner.nextLine();
                                                            } while (menu.descriptionVal(description) == false);

                                                            do {
                                                                System.out.println("-Category-");
                                                                System.out.println("1. Food");
                                                                System.out.println("2. Beverage");
                                                                System.out.print("Choice > ");
                                                                selCategory = utils.nonEmptyInput().charAt(0);

                                                                switch (selCategory) {
                                                                    case '1':
                                                                        category = "Food";
                                                                        break;

                                                                    case '2':
                                                                        category = "Beverage";
                                                                        break;

                                                                    default:
                                                                        System.out.println("\n*** Please select 1 or 2 only. ***");
                                                                        category = null;
                                                                        break;
                                                                }
                                                            } while (selCategory != '1' && selCategory != '2');

                                                            do {
                                                                do {
                                                                    try {
                                                                        System.out.print("Stock: ");
                                                                        stock = scanner.nextInt();
                                                                        scanner.nextLine();
                                                                        validInput = true; // If no exception is thrown, input is valid
                                                                    } catch (InputMismatchException e) {
                                                                        stock = 0;
                                                                        scanner.nextLine();
                                                                        validInput = false;
                                                                        System.out.println("\n*** Invalid stock. Please enter an integer. ***");
                                                                    }
                                                                } while (validInput == false);
                                                            } while (menu.stockVal(stock) == false);

                                                            do {
                                                                do {
                                                                    try {
                                                                        System.out.print("New price: ");
                                                                        price = scanner.nextDouble();
                                                                        scanner.nextLine();
                                                                        validInput = true; // If no exception is thrown, input is valid
                                                                    } catch (InputMismatchException e) {
                                                                        price = 0;
                                                                        scanner.nextLine();
                                                                        validInput = false;
                                                                        System.out.println("\n*** Invalid stock. Please enter an integer or decimals. ***");
                                                                    }
                                                                } while (validInput == false);
                                                            } while (menu.priceVal(price) == false);
                                                            price = Double.parseDouble(decimalFormat.format(price));

                                                            newMenuItem = new MenuItem(description, category, stock, price);
                                                            utils.store("menu.txt", newMenuItem);
                                                            System.out.println("\nMenu item " + newMenuItem.getItemCode() + " created successfully");
                                                            break;

                                                        case '2':
                                                            // edit menu
                                                            System.out.print("Enter menu item code to edit: ");
                                                            itemCode = scanner.nextLine();
                                                            menu.setItemCode(itemCode);

                                                            if (menu.findID(menu) == false) {
                                                                System.out.println("\n *** Menu item code not found. ***");
                                                                break;
                                                            }

                                                            do {
                                                                System.out.println("\n--- Edit menu ---");
                                                                menu.displayMenu(staff);
                                                                System.out.println("");
                                                                System.out.println("Field to edit:");
                                                                System.out.println("1. Description");
                                                                System.out.println("2. Category");
                                                                System.out.println("3. Stock");
                                                                System.out.println("4. Price");
                                                                System.out.println("5. Back");
                                                                System.out.print("Choice > ");
                                                                selField = utils.nonEmptyInput().charAt(0);

                                                                switch (selField) {
                                                                    case '1':
                                                                        do {
                                                                            System.out.print("New description: ");
                                                                            description = scanner.nextLine();
                                                                        } while (menu.descriptionVal(description) == false);
                                                                        menu.editMenu(itemCode, "description", description);
                                                                        selField = '5';
                                                                        break;

                                                                    case '2':
                                                                        do {
                                                                            System.out.println("-Category-");
                                                                            System.out.println("1. Food");
                                                                            System.out.println("2. Beverage");
                                                                            System.out.print("Choice > ");
                                                                            selCategory = utils.nonEmptyInput().charAt(0);

                                                                            switch (selCategory) {
                                                                                case '1':
                                                                                    category = "Food";
                                                                                    break;

                                                                                case '2':
                                                                                    category = "Beverage";
                                                                                    break;

                                                                                default:
                                                                                    System.out.println("\n*** Please select 1 or 2 only. ***");
                                                                                    category = null;
                                                                                    break;
                                                                            }
                                                                        } while (selCategory != '1' && selCategory != '2');
                                                                        menu.editMenu(itemCode, "category", category);
                                                                        selField = '5';
                                                                        break;

                                                                    case '3':
                                                                        do {
                                                                            do {
                                                                                try {
                                                                                    System.out.print("Stock: ");
                                                                                    stock = scanner.nextInt();
                                                                                    scanner.nextLine();
                                                                                    validInput = true; // If no exception is thrown, input is valid
                                                                                } catch (InputMismatchException e) {
                                                                                    stock = 0;
                                                                                    scanner.nextLine();
                                                                                    validInput = false;
                                                                                    System.out.println("\n*** Invalid stock. Please enter an integer. ***");
                                                                                }
                                                                            } while (validInput == false);
                                                                        } while (menu.stockVal(stock) == false);
                                                                        menu.editMenu(itemCode, "stock", Integer.toString(stock));
                                                                        selField = '5';
                                                                        break;

                                                                    case '4':
                                                                        do {
                                                                            do {
                                                                                try {
                                                                                    System.out.print("New price: ");
                                                                                    price = scanner.nextDouble();
                                                                                    scanner.nextLine();
                                                                                    validInput = true; // If no exception is thrown, input is valid
                                                                                } catch (InputMismatchException e) {
                                                                                    price = 0;
                                                                                    scanner.nextLine();
                                                                                    validInput = false;
                                                                                    System.out.println("\n*** Invalid stock. Please enter an integer or decimals. ***");
                                                                                }
                                                                            } while (validInput == false);
                                                                        } while (menu.priceVal(price) == false);
                                                                        menu.editMenu(itemCode, "price", decimalFormat.format(price));
                                                                        selField = '5';
                                                                        break;

                                                                    case '5':
                                                                        break;

                                                                    default:
                                                                        System.out.println("\n*** Please select 1-5 only. ***");
                                                                        break;
                                                                }
                                                            } while (selField != '5');
                                                            break;

                                                        case '3':
                                                            System.out.println("\n--- Search ---");
                                                            System.out.print("Term: ");
                                                            term = scanner.nextLine();
                                                            while (term.isEmpty()) {
                                                                System.out.println("*** Please enter something. ***\n");
                                                                System.out.print("Term: ");
                                                                term = scanner.nextLine();
                                                            }

                                                            System.out.println("\n--- Search result ---");
                                                            menu.searchMenu(term, staff);
                                                            utils.pressEnter();
                                                            break;

                                                        case '4':
                                                            // back
                                                            break;

                                                        default:
                                                            System.out.println("\n*** Please enter 1-4 only. ***");
                                                            break;
                                                    }
                                                } while (selMenu != '4');
                                                break;

                                            case '5':
                                                do {
                                                    System.out.println("\n--- Sales Portal ---");
                                                    order.readOrder();
                                                    System.out.println("");
                                                    System.out.println("1. Change status");
                                                    System.out.println("2. Back");
                                                    System.out.print("Choice > ");
                                                    selManageOrder = utils.nonEmptyInput().charAt(0);

                                                    switch (selManageOrder) {
                                                        case '1':
                                                            do {
                                                                System.out.println("Status: ");
                                                                System.out.println("1. Completed ");
                                                                System.out.println("2. Cancelled ");
                                                                System.out.println("3. Back ");
                                                                System.out.print("Choice > ");
                                                                selStatus = utils.nonEmptyInput().charAt(0);

                                                                switch (selStatus) {
                                                                    case '1':
                                                                        do {
                                                                            System.out.print("Order ID: ");
                                                                            orderID = scanner.nextLine();
                                                                        } while (order.orderIdVal(orderID) == false);
                                                                        order.editOrderStatus(orderID, "Completed");
                                                                        selStatus = '3';
                                                                        break;

                                                                    case '2':
                                                                        do {
                                                                            System.out.print("Order ID: ");
                                                                            orderID = scanner.nextLine();
                                                                        } while (order.orderIdVal(orderID) == false);
                                                                        order.editOrderStatus(orderID, "Cancelled");
                                                                        selStatus = '3';
                                                                        break;

                                                                    case '3':
                                                                        break;

                                                                    default:
                                                                        System.out.println("*** Please select 1-3 only. ***\n");
                                                                        break;
                                                                }
                                                            } while (selStatus != '3');
                                                            break;
                                                        case '2':
                                                            break;
                                                        default:
                                                            System.out.println("*** Please select 1 or 2 only. ***\n");
                                                            break;
                                                    }
                                                } while (selManageOrder != '2');
                                                break;

                                            case '6':
                                                do {
                                                    System.out.println("\n--- Summary Portal ---");
                                                    System.out.println("1. Sales");
                                                    System.out.println("2. Back");
                                                    System.out.print("Choice > ");
                                                    selSummary = utils.nonEmptyInput().charAt(0);

                                                    switch (selSummary) {
                                                        case '1':
                                                            do {
                                                                System.out.println("\nType of Sales Report: ");
                                                                System.out.println("1. Overall");
                                                                System.out.println("2. Food");
                                                                System.out.println("3. Beverage");
                                                                System.out.println("4. Back");
                                                                System.out.print("Choice > ");
                                                                selSalesReport = utils.nonEmptyInput().charAt(0);

                                                                switch (selSalesReport) {
                                                                    case '1':
                                                                        summary.salesReport("");
                                                                        utils.pressEnter();
                                                                        break;
                                                                    case '2':
                                                                        summary.salesReport("Food");
                                                                        utils.pressEnter();
                                                                        break;

                                                                    case '3':
                                                                        summary.salesReport("Beverage");
                                                                        utils.pressEnter();
                                                                        break;

                                                                    case '4':
                                                                        break;

                                                                    default:
                                                                        System.out.println("\n*** Please select 1-4 only. ***");
                                                                        break;
                                                                }
                                                            } while (selSalesReport != '4');
                                                            break;

                                                        case '2':
                                                            break;

                                                        default:
                                                            System.out.println("\n*** Please select 1-2 only. ***");
                                                            break;
                                                    }
                                                } while (selSummary != '2');
                                                break;

                                            case '7':
                                                // logout
                                                selLogin = '3';
                                                break;
                                            default:
                                                System.out.println("\n*** Please enter 1 to 7 only. ***");
                                                break;
                                        }
                                    } while (selStaff != '7');

                                } else if (currentStaff.getPosition().equals("Staff") == true) {
                                    // staff only
                                    do {
                                        System.out.println("\n--- Management Portal ---");
                                        System.out.println("1. Profile");
                                        System.out.println("2. Member");
                                        System.out.println("3. Menu");
                                        System.out.println("4. Sales");
                                        System.out.println("5. Summary");
                                        System.out.println("6. Logout");
                                        System.out.print("Choice > ");
                                        selStaff = utils.nonEmptyInput().charAt(0);

                                        switch (selStaff) {
                                            case '1':
                                                // Profile
                                                do {
                                                    System.out.println("\n--- Profile ---");
                                                    currentStaff.profileStaff(currentStaff.getStaffID());
                                                    System.out.println("");
                                                    currentPerson.profilePersonal(currentStaff.getTelNo());
                                                    System.out.println("");
                                                    System.out.println("Field to edit: ");
                                                    System.out.println("1. Username");
                                                    System.out.println("2. Password");
                                                    System.out.println("3. Name");
                                                    System.out.println("4. Address");
                                                    System.out.println("5. Back");
                                                    System.out.print("Choice > ");
                                                    selProfile = utils.nonEmptyInput().charAt(0);

                                                    switch (selProfile) {
                                                        case '1':
                                                            do {
                                                                System.out.print("New username: ");
                                                                username = scanner.nextLine();
                                                            } while (staff.usernameVal(username) == false);
                                                            currentStaff.editStaff(currentStaff.getStaffID(), "username", username);
                                                            selProfile = 0;
                                                            break;

                                                        case '2':
                                                            do {
                                                                System.out.print("New password: ");
                                                                password = scanner.nextLine();
                                                            } while (account.passwordVal(password) == false);
                                                            currentStaff.editStaff(currentStaff.getStaffID(), "password", password);
                                                            break;

                                                        case '3':
                                                            do {
                                                                System.out.print("New name: ");
                                                                name = scanner.nextLine();
                                                            } while (account.passwordVal(password) == false);
                                                            person.newPersonal(currentStaff.getTelNo(), "name", name);
                                                            break;

                                                        case '4':
                                                            System.out.println("\n--- New address section ---");
                                                            System.out.print("Unit: ");
                                                            unit = scanner.nextLine();
                                                            while (unit.isEmpty()) {
                                                                System.out.println("*** Please enter something. ***\n");
                                                                System.out.print("Unit: ");
                                                                unit = scanner.nextLine();
                                                            }

                                                            System.out.print("Street: ");
                                                            street = scanner.nextLine();
                                                            while (street.isEmpty()) {
                                                                System.out.println("*** Please enter something. ***\n");
                                                                System.out.print("Street: ");
                                                                street = scanner.nextLine();
                                                            }

                                                            do {
                                                                System.out.print("City: ");
                                                                city = scanner.nextLine();
                                                            } while (address.cityVal(city) == false);

                                                            do {
                                                                System.out.print("State: ");
                                                                state = scanner.nextLine();
                                                            } while (address.stateVal(state) == false);

                                                            do {
                                                                System.out.print("Zip Code: ");
                                                                zip = scanner.nextLine();
                                                            } while (address.zipVal(zip) == false);

                                                            newAddress = new Address(unit, street, city, state, zip);
                                                            person.newPersonal(currentStaff.getTelNo(), "address", newAddress.toString());
                                                            break;

                                                        case '5':
                                                            break;

                                                        default:
                                                            System.out.println("\n*** Please enter 1-5 only. ***");
                                                            break;
                                                    }
                                                } while (selProfile != '5');
                                                break;

                                            case '2':
                                                do {
                                                    System.out.println("\n--- Member Management Portal ---");
                                                    member.readMember();
                                                    System.out.println("");
                                                    System.out.println("1. Create new member");
                                                    System.out.println("2. Edit member");
                                                    System.out.println("3. Member activation");
                                                    System.out.println("4. Back");
                                                    System.out.print("Choice > ");
                                                    selManageMember = utils.nonEmptyInput().charAt(0);

                                                    switch (selManageMember) {
                                                        case '1':
                                                            // create new member
                                                            System.out.println("\n--- Create new member ---");
                                                            System.out.println("All fields are required to fill up.");
                                                            System.out.println("\n-Personal info-");

                                                            do {
                                                                System.out.print("Phone number: ");
                                                                telNo = scanner.nextLine();
                                                            } while (person.telNoVal(telNo) == false);

                                                            if (person.regPersonVal(telNo) == true) {
                                                                do {
                                                                    System.out.print("Name: ");
                                                                    name = scanner.nextLine();
                                                                } while (person.nameVal(name) == false);

                                                                do {
                                                                    System.out.print("DOB: ");
                                                                    DOB = scanner.nextLine();
                                                                } while (person.DOBVal(DOB) == false);

                                                                System.out.println("\n-Address section-");

                                                                System.out.print("Unit: ");
                                                                unit = scanner.nextLine();
                                                                while (unit.isEmpty()) {
                                                                    System.out.println("*** Please enter something. ***\n");
                                                                    System.out.print("Unit: ");
                                                                    unit = scanner.nextLine();
                                                                }

                                                                System.out.print("Street: ");
                                                                street = scanner.nextLine();
                                                                while (street.isEmpty()) {
                                                                    System.out.println("*** Please enter something. ***\n");
                                                                    System.out.print("Street: ");
                                                                    street = scanner.nextLine();
                                                                }

                                                                do {
                                                                    System.out.print("City: ");
                                                                    city = scanner.nextLine();
                                                                } while (address.cityVal(city) == false);

                                                                do {
                                                                    System.out.print("State: ");
                                                                    state = scanner.nextLine();
                                                                } while (address.stateVal(state) == false);

                                                                do {
                                                                    System.out.print("Zip Code: ");
                                                                    zip = scanner.nextLine();
                                                                } while (address.zipVal(zip) == false);

                                                                do {
                                                                    System.out.print("\nConfirm your information? (Y/N) > ");
                                                                    regConf = utils.nonEmptyInput().charAt(0);

                                                                    switch (regConf) {
                                                                        case 'Y':
                                                                        case 'y':
                                                                            newAddress = new Address(unit, street, city, state, zip);
                                                                            Person newPerson = new Person(telNo, name, DOB, newAddress);

                                                                            utils.store("person.txt", newPerson);

                                                                            System.out.println("\n-Account section-");
                                                                            do {
                                                                                System.out.print("Username: ");
                                                                                username = scanner.nextLine();
                                                                            } while (member.usernameVal(username) == false);

                                                                            do {
                                                                                System.out.print("Password: ");
                                                                                password = scanner.nextLine();
                                                                            } while (account.passwordVal(password) == false);

                                                                            newMember = new Member(telNo, username, password);
                                                                            utils.store("member.txt", newMember);
                                                                            System.out.println("\nMember " + newMember.getMemberID() + " created successfully.");
                                                                            break;

                                                                        case 'N':
                                                                        case 'n':
                                                                            break;

                                                                        default:
                                                                            System.out.println("\n*** Invalid input. Enter 'Y' for yes or 'N' for no. ***");
                                                                            regConf = 0;
                                                                            break;
                                                                    }
                                                                } while (regConf == 0);
                                                            } else {
                                                                do {
                                                                    System.out.println("Phone number exists.");
                                                                    System.out.print("\nConfirm create a new account? (Y/N) > ");
                                                                    regConf = utils.nonEmptyInput().charAt(0);

                                                                    switch (regConf) {
                                                                        case 'Y':
                                                                        case 'y':
                                                                            System.out.println("\n-Account section-");
                                                                            do {
                                                                                System.out.print("Username: ");
                                                                                username = scanner.nextLine();
                                                                            } while (member.usernameVal(username) == false);

                                                                            do {
                                                                                System.out.print("Password: ");
                                                                                password = scanner.nextLine();
                                                                            } while (account.passwordVal(password) == false);

                                                                            newMember = new Member(telNo, username, password);
                                                                            utils.store("member.txt", newMember);
                                                                            System.out.println("\nMember " + newMember.getMemberID() + " created successfully.");
                                                                            break;

                                                                        case 'N':
                                                                        case 'n':
                                                                            break;

                                                                        default:
                                                                            regConf = 0;
                                                                            break;
                                                                    }
                                                                } while (regConf == 0);
                                                            }
                                                            break;

                                                        case '2':
                                                            // edit member
                                                            System.out.print("Enter member ID to edit: ");
                                                            memberID = scanner.nextLine();
                                                            member.setMemberID(memberID);

                                                            if (account.findID(member) == false) {
                                                                System.out.println("\n*** Member ID not found. ***");
                                                                break;
                                                            }

                                                            do {
                                                                System.out.println("\nField to edit: ");
                                                                System.out.println("1. Username");
                                                                System.out.println("2. Password");
                                                                System.out.println("3. Back");
                                                                System.out.print("Choice > ");
                                                                selField = utils.nonEmptyInput().charAt(0);

                                                                switch (selField) {
                                                                    case '1':
                                                                        // edit username
                                                                        do {
                                                                            System.out.print("New username: ");
                                                                            username = scanner.nextLine();
                                                                        } while (staff.usernameVal(username) == false);
                                                                        member.editMember(memberID, "username", username);
                                                                        selField = '3';
                                                                        break;

                                                                    case '2':
                                                                        // edit password
                                                                        do {
                                                                            System.out.print("New password: ");
                                                                            password = scanner.nextLine();
                                                                        } while (account.passwordVal(password) == false);
                                                                        member.editMember(memberID, "password", password);
                                                                        selField = '3';
                                                                        break;

                                                                    case '3':
                                                                        // back
                                                                        break;

                                                                    default:
                                                                        System.out.println("\n*** Please enter 1-3 only. ***");
                                                                        break;
                                                                }
                                                            } while (selField != '3');
                                                            break;

                                                        case '3':
                                                            // staff activation
                                                            System.out.print("Enter member ID to edit: ");
                                                            memberID = scanner.nextLine();
                                                            member.setMemberID(memberID);

                                                            if (account.findID(member) == false) {
                                                                System.out.println("\n*** Member ID not found. ***");
                                                                break;
                                                            }

                                                            do {
                                                                System.out.println("Status: ");
                                                                System.out.println("1. Active");
                                                                System.out.println("2. Disable");
                                                                System.out.println("3. Back");
                                                                System.out.print("Choice > ");
                                                                selField = utils.nonEmptyInput().charAt(0);

                                                                switch (selField) {
                                                                    case '1':
                                                                        // activate
                                                                        member.editMember(memberID, "status", "Active");
                                                                        selField = '3';
                                                                        break;

                                                                    case '2':
                                                                        // deactive
                                                                        member.editMember(memberID, "status", "Disabled");
                                                                        selField = '3';
                                                                        break;

                                                                    case '3':
                                                                        // back
                                                                        break;

                                                                    default:
                                                                        System.out.println("\n*** Please enter 1-3 only. ***");
                                                                        break;
                                                                }
                                                            } while (selField != '3');
                                                            break;
                                                        case '4':
                                                            // logout
                                                            break;
                                                        default:
                                                            System.out.println("\n*** Please enter 1-4 only. ***");
                                                            break;
                                                    }
                                                } while (selManageMember != '4');
                                                break;

                                            case '3':
                                                do {
                                                    System.out.println("\n--- Menu Portal ---");
                                                    menu.displayMenu(staff);
                                                    System.out.println("");
                                                    System.out.println("1. Create");
                                                    System.out.println("2. Edit");
                                                    System.out.println("3. Search");
                                                    System.out.println("4. Back");
                                                    System.out.print("Choice > ");
                                                    selMenu = utils.nonEmptyInput().charAt(0);

                                                    switch (selMenu) {
                                                        case '1':
                                                            // create new menu
                                                            System.out.println("\n--- New menu item ---");
                                                            do {
                                                                System.out.print("Description: ");
                                                                description = scanner.nextLine();
                                                            } while (menu.descriptionVal(description) == false);

                                                            do {
                                                                System.out.println("-Category-");
                                                                System.out.println("1. Food");
                                                                System.out.println("2. Beverage");
                                                                System.out.print("Choice > ");
                                                                selCategory = utils.nonEmptyInput().charAt(0);

                                                                switch (selCategory) {
                                                                    case '1':
                                                                        category = "Food";
                                                                        break;

                                                                    case '2':
                                                                        category = "Beverage";
                                                                        break;

                                                                    default:
                                                                        System.out.println("\n*** Please select 1 or 2 only. ***");
                                                                        category = null;
                                                                        break;
                                                                }
                                                            } while (selCategory != '1' && selCategory != '2');

                                                            do {
                                                                do {
                                                                    try {
                                                                        System.out.print("Stock: ");
                                                                        stock = scanner.nextInt();
                                                                        scanner.nextLine();
                                                                        validInput = true; // If no exception is thrown, input is valid
                                                                    } catch (InputMismatchException e) {
                                                                        stock = 0;
                                                                        scanner.nextLine();
                                                                        validInput = false;
                                                                        System.out.println("\n*** Invalid stock. Please enter an integer. ***");
                                                                    }
                                                                } while (validInput == false);
                                                            } while (menu.stockVal(stock) == false);

                                                            do {
                                                                do {
                                                                    try {
                                                                        System.out.print("New price: ");
                                                                        price = scanner.nextDouble();
                                                                        scanner.nextLine();
                                                                        validInput = true; // If no exception is thrown, input is valid
                                                                    } catch (InputMismatchException e) {
                                                                        price = 0;
                                                                        scanner.nextLine();
                                                                        validInput = false;
                                                                        System.out.println("\n*** Invalid stock. Please enter an integer or decimals. ***");
                                                                    }
                                                                } while (validInput == false);
                                                            } while (menu.priceVal(price) == false);
                                                            price = Double.parseDouble(decimalFormat.format(price));

                                                            newMenuItem = new MenuItem(description, category, stock, price);
                                                            utils.store("menu.txt", newMenuItem);
                                                            System.out.println("\nMenu item " + newMenuItem.getItemCode() + " created successfully");
                                                            break;

                                                        case '2':
                                                            // edit menu
                                                            System.out.print("Enter menu item code to edit: ");
                                                            itemCode = scanner.nextLine();
                                                            menu.setItemCode(itemCode);

                                                            if (menu.findID(menu) == false) {
                                                                System.out.println("\n *** Menu item code not found. ***");
                                                                break;
                                                            }

                                                            do {
                                                                System.out.println("\n--- Edit menu ---");
                                                                menu.displayMenu(staff);
                                                                System.out.println("");
                                                                System.out.println("Field to edit:");
                                                                System.out.println("1. Description");
                                                                System.out.println("2. Category");
                                                                System.out.println("3. Stock");
                                                                System.out.println("4. Price");
                                                                System.out.println("5. Back");
                                                                System.out.print("Choice > ");
                                                                selField = utils.nonEmptyInput().charAt(0);

                                                                switch (selField) {
                                                                    case '1':
                                                                        do {
                                                                            System.out.print("New description: ");
                                                                            description = scanner.nextLine();
                                                                        } while (menu.descriptionVal(description) == false);
                                                                        menu.editMenu(itemCode, "description", description);
                                                                        selField = '5';
                                                                        break;

                                                                    case '2':
                                                                        do {
                                                                            System.out.println("-Category-");
                                                                            System.out.println("1. Food");
                                                                            System.out.println("2. Beverage");
                                                                            System.out.print("Choice > ");
                                                                            selCategory = utils.nonEmptyInput().charAt(0);

                                                                            switch (selCategory) {
                                                                                case '1':
                                                                                    category = "Food";
                                                                                    break;

                                                                                case '2':
                                                                                    category = "Beverage";
                                                                                    break;

                                                                                default:
                                                                                    System.out.println("\n*** Please select 1 or 2 only. ***");
                                                                                    category = null;
                                                                                    break;
                                                                            }
                                                                        } while (selCategory != '1' && selCategory != '2');
                                                                        menu.editMenu(itemCode, "category", category);
                                                                        selField = '5';
                                                                        break;

                                                                    case '3':
                                                                        do {
                                                                            do {
                                                                                try {
                                                                                    System.out.print("Stock: ");
                                                                                    stock = scanner.nextInt();
                                                                                    scanner.nextLine();
                                                                                    validInput = true; // If no exception is thrown, input is valid
                                                                                } catch (InputMismatchException e) {
                                                                                    stock = 0;
                                                                                    scanner.nextLine();
                                                                                    validInput = false;
                                                                                    System.out.println("\n*** Invalid stock. Please enter an integer. ***");
                                                                                }
                                                                            } while (validInput == false);
                                                                        } while (menu.stockVal(stock) == false);
                                                                        menu.editMenu(itemCode, "stock", Integer.toString(stock));
                                                                        selField = '5';
                                                                        break;

                                                                    case '4':
                                                                        do {
                                                                            do {
                                                                                try {
                                                                                    System.out.print("New price: ");
                                                                                    price = scanner.nextDouble();
                                                                                    scanner.nextLine();
                                                                                    validInput = true; // If no exception is thrown, input is valid
                                                                                } catch (InputMismatchException e) {
                                                                                    price = 0;
                                                                                    scanner.nextLine();
                                                                                    validInput = false;
                                                                                    System.out.println("\n*** Invalid stock. Please enter an integer or decimals. ***");
                                                                                }
                                                                            } while (validInput == false);
                                                                        } while (menu.priceVal(price) == false);
                                                                        menu.editMenu(itemCode, "price", decimalFormat.format(price));
                                                                        selField = '5';
                                                                        break;

                                                                    case '5':
                                                                        break;

                                                                    default:
                                                                        System.out.println("\n*** Please select 1-5 only. ***");
                                                                        break;
                                                                }
                                                            } while (selField != '5');
                                                            break;

                                                        case '3':
                                                            System.out.println("\n--- Search ---");
                                                            System.out.print("Term: ");
                                                            term = scanner.nextLine();
                                                            while (term.isEmpty()) {
                                                                System.out.println("*** Please enter something. ***\n");
                                                                System.out.print("Term: ");
                                                                term = scanner.nextLine();
                                                            }

                                                            System.out.println("\n--- Search result ---");
                                                            menu.searchMenu(term, staff);
                                                            utils.pressEnter();
                                                            break;

                                                        case '4':
                                                            // back
                                                            break;

                                                        default:
                                                            System.out.println("\n*** Please enter 1-4 only. ***");
                                                            break;
                                                    }
                                                } while (selMenu != '4');
                                                break;

                                            case '4':
                                                do {
                                                    System.out.println("\n--- Sales Portal ---");
                                                    order.readOrder();
                                                    System.out.println("");
                                                    System.out.println("1. Change status");
                                                    System.out.println("2. Back");
                                                    System.out.print("Choice > ");
                                                    selManageOrder = utils.nonEmptyInput().charAt(0);

                                                    switch (selManageOrder) {
                                                        case '1':
                                                            do {
                                                                System.out.println("Status: ");
                                                                System.out.println("1. Completed ");
                                                                System.out.println("2. Cancelled ");
                                                                System.out.println("3. Back ");
                                                                System.out.print("Choice > ");
                                                                selStatus = utils.nonEmptyInput().charAt(0);

                                                                switch (selStatus) {
                                                                    case '1':
                                                                        do {
                                                                            System.out.print("Order ID: ");
                                                                            orderID = scanner.nextLine();
                                                                        } while (order.orderIdVal(orderID) == false);
                                                                        order.editOrderStatus(orderID, "Completed");
                                                                        break;

                                                                    case '2':
                                                                        do {
                                                                            System.out.print("Order ID: ");
                                                                            orderID = scanner.nextLine();
                                                                        } while (order.orderIdVal(orderID) == false);
                                                                        order.editOrderStatus(orderID, "Cancelled");
                                                                        break;

                                                                    case '3':
                                                                        break;

                                                                    default:
                                                                        System.out.println("*** Please select 1-3 only. ***\n");
                                                                        break;
                                                                }
                                                            } while (selStatus != '3');
                                                            break;
                                                        case '2':
                                                            break;
                                                        default:
                                                            System.out.println("*** Please select 1 or 2 only. ***\n");
                                                            break;
                                                    }
                                                } while (selManageOrder != '2');
                                                break;

                                            case '5':
                                                do {
                                                    System.out.println("\n--- Summary Portal ---");
                                                    System.out.println("1. Sales");
                                                    System.out.println("2. Back");
                                                    System.out.print("Choice > ");
                                                    selSummary = utils.nonEmptyInput().charAt(0);

                                                    switch (selSummary) {
                                                        case '1':
                                                            do {
                                                                System.out.println("\nType of Sales Report: ");
                                                                System.out.println("1. Overall");
                                                                System.out.println("2. Food");
                                                                System.out.println("3. Beverage");
                                                                System.out.println("4. Back");
                                                                System.out.print("Choice > ");
                                                                selSalesReport = utils.nonEmptyInput().charAt(0);

                                                                switch (selSalesReport) {
                                                                    case '1':
                                                                        summary.salesReport("");
                                                                        utils.pressEnter();
                                                                        break;
                                                                    case '2':
                                                                        summary.salesReport("Food");
                                                                        utils.pressEnter();
                                                                        break;

                                                                    case '3':
                                                                        summary.salesReport("Beverage");
                                                                        utils.pressEnter();
                                                                        break;

                                                                    case '4':
                                                                        break;

                                                                    default:
                                                                        System.out.println("\n*** Please select 1-4 only. ***");
                                                                        break;
                                                                }
                                                            } while (selSalesReport != '4');
                                                            break;

                                                        case '2':
                                                            break;

                                                        default:
                                                            System.out.println("\n*** Please select 1-2 only. ***");
                                                            break;
                                                    }
                                                } while (selSummary != '2');
                                                break;

                                            case '6':
                                                // logout
                                                selLogin = '3';
                                                break;
                                            default:
                                                System.out.println("\n*** Please enter 1 to 6 only. ***");
                                                break;
                                        }
                                    } while (selStaff != '6');
                                }
                                break;

                            case '3':
                                //back
                                break;

                            default:
                                System.out.println("\n*** Please enter 1-3 only. ***");
                                break;
                        }
                    } while (selLogin != '3');
                    break;
                case '3':
                    // exit
                    System.out.println("Exit the program");
                    System.exit(0);

                default:
                    System.out.println("\n*** Please enter 1-3 only. ***");
                    break;
            }
            System.out.println("Thank you!");
        } while (selStart != '3');
    }
}
