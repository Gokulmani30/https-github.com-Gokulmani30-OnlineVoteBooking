package project;

import java.util.Scanner;

public class VotingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Voting voting = new Voting();

        int choice;
do {
        System.out.println("\n===== ONLINE VOTING SYSTEM =====");

        System.out.println("1. Vote");
        System.out.println("2. View Result");
        System.out.println("3. Exit");

        System.out.print("Enter Choice : ");
        choice = sc.nextInt();

        switch (choice) {

        case 1:

            try {

                System.out.print("Enter Voter ID : ");
                int voterId = sc.nextInt();

                voting.showCandidates();

                System.out.print("Select Candidate ID : ");
                int candidateId = sc.nextInt();

                voting.castVote(voterId, candidateId);

            } catch (InvalidVoterException e) {

                System.out.println("Error : " + e.getMessage());

            } catch (Exception e) {

                System.out.println("Invalid Input");
                sc.nextLine();
            }

            break;

        case 2:

            voting.showResults();
            break;

        case 3:

            System.out.println("Thank You");
            break;

        default:

            System.out.println("Invalid Choice");
        }

    } while (choice != 3);

        sc.close();
    }
}