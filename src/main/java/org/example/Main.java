package org.example;

import java.util.Scanner;



public class Main {
    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);


        // books
        Books[] books = new Books[]{
                new Books(1, "978-0-2620-6266-4", "101 Things I Learned in Architecture School", false, ""),
                new Books(2, "978-1-7282-6073-0", "A Game of Fate", false, ""),
                new Books(3, "978-1-5387-2913-7", "Adulting : How to Become a Grown-up in 535 Easy(ish) Steps", false, ""),
                new Books(4, "978-0-0627-3634-5", "America Sign Language Dictionary, Third Edition", false, ""),
                new Books(5, "978-1-4654-7475-9", "Art: The Definitive Visual Guide (DK Definitive Cultural Histories)", false, ""),
                new Books(6, "978-1-6175-9030-6", "Christopher Columbus and the Afrikan Holocaust: Slavery and the Rise of the European Capitalism", false, ""),
                new Books(7, "978-1-4424-4130-9", "Dead City", false, ""),
                new Books(8, "978-1-2507-7301-2", "Ender's Games", false, ""),
                new Books(9, "978-1-4654-8640-0", "Fashion, New Edition: The Definitive Visual Guide (DK Definitive Cultural Histories)", false, ""),
                new Books(10, "978-0-3163-2793-0", "I Am Malala: How One Girl Stood Up for Education and Changed the World", false, ""),
                new Books(11, "978-0-4702-4587-3", "Motorcycling for Dummies", false, ""),
                new Books(12, "978-0-3455-3980-9", "Red Rising", false, ""),
                new Books(13, "978-1-7795-0301-5", "Rwby", false, ""),
                new Books(14, "978-1-1198-6856-9", "Starting a Business All-in-One for Dummies", false, ""),
                new Books(15, "978-1-5565-2072-3", "The African Origin of Civilization: Myth or Reality", false, ""),
                new Books(16, "978-0-3165-4143-5", "The Bone Shard Daughter (The Drowning Empire,1)", false, ""),
                new Books(17, "978-1-6818-8895-8", "The Complete Cocktail Manual", false, ""),
                new Books(18, "null", "The Leadership Edge: When Failure is not an Option", false, ""),
                new Books(19, "978-0-7564-0791-9", "The Wise Man's Fear", false, ""),
                new Books(20, "978-0-4650-9708-1", "Three Essays on The Theory of Sexuality", false, "")
        };

        System.out.println("Welcome to the Library!");

        //while loop test
        while(true){
            System.out.println(" 1. Show Available Books" +
                    "\n 2. Show Checked Out Books" +
                    "\n 3. Exit");

            int info = scanner.nextInt();

            if (info == 1) {
                System.out.println("\nAvailable Books:");
                for (Books b : books) {
                    if (b.isCheckedout() == false) {
                        System.out.print(b.getId() + " " + "ISBN: " + b.getIsbn() + " " + "Title: " + b.getTitle());
                        System.out.println();
                        Thread.sleep(100);
                    }
                }

                System.out.println("Would you like to check out a Book? \n" +
                        " 1. Yes" +
                        "\n 2. No");

                int book = scanner.nextInt();

                if (book == 1) {
                    System.out.println("What Book would you like to check out? ");
                    int bookID = scanner.nextInt();

                    scanner.nextLine();

                    System.out.println("What is your name? ");
                    String name = scanner.nextLine();


                    for (Books b : books) {
                        if (b.getId() == bookID) {
                            b.checkout(name);
                        }
                    }
                }
            }
            else if(info == 2) {
                System.out.println("\nChecked out Books:");
                    for (Books b : books) {
                        if (b.isCheckedout() == true) {
                            System.out.print(b.getId() + " " + "ISBN: " + b.getIsbn() + " " + "Title: " + b.getTitle() + " /  Checked out to: " + b.getCheckedOutTo());
                            System.out.println();
                            Thread.sleep(100);
                        }
                    }
                System.out.println("Would you like to check in a Book? \n" +
                        " 1.Yes" +
                        "\n 2.No"
                );
                int checkIN = scanner.nextInt();

                if(checkIN == 1){
                    System.out.println("What Book would you like to check out? ");
                    int bookID = scanner.nextInt();

                    for (Books b : books) {
                        if (b.getId() == bookID) {
                            b.checkIn();
                        }
                    }
                }



            }
            else{
                        System.out.println("Thank you for visiting our Library");
                        System.exit(0);
                    }








        }














        }
            



    }


