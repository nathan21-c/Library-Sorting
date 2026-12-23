import java.util.Scanner;

public class Node{
    String nodeType;
    Node subNode;
    Node nextSibling;
}

public void main(String[] args){
    Node root = new Node();
    root.nodeType = "Library";
    Scanner scan = new Scanner(System.in);
    System.out.println("Welcome to the library sorter! Press q when you are ready to quit.");
    System.out.println("Please enter the first genre of media you would like to add.");
    String input = scan.nextLine();
    root.subNode = new Node();
    root.subNode.nodeType = input;
    while (!input.equals("q")){
        System.out.println("Press 1 if you would like to add a piece of media to a genre");
        System.out.println("Press 2 if you would like to add a new genre");
        System.out.println("Press 3 if you want to view the library");
        input = scan.nextLine();
        if (!input.equals("q")){
            if(input.equals("1")){
            System.out.println("Please enter the genre you would like to add media to.");
            input = scan.nextLine();
            Node currentNode = root.subNode;
                while(currentNode != null){
                    if(currentNode.nodeType.equals(input)){
                        while(currentNode.nextSibling != null){
                            currentNode = currentNode.nextSibling;
                        }
                        System.out.println("Please enter the name of the media you would like to add.");
                        input = scan.nextLine();
                        Node newNode = new Node();
                        newNode.nodeType = input;
                        currentNode.nextSibling = newNode;
                        break;
                    }
                    currentNode = currentNode.subNode;
                }
            }
            else if(input.equals("2")){
                System.out.println("Please enter the genre you would like to add.");
                input = scan.nextLine();
                Node newNode = new Node();
                newNode.nodeType = input;
                Node currentNode = root.subNode;
                while(currentNode.subNode != null){
                    currentNode = currentNode.subNode;
                }
                currentNode.subNode = newNode;
            }
            else if(input.equals("3")){
                Node currentNode = root.subNode;
                while(currentNode != null){
                    System.out.println(currentNode.nodeType);
                    Node mediaLister = currentNode.nextSibling;
                    while(mediaLister != null){
                        System.out.println(" " + mediaLister.nodeType);
                        mediaLister = mediaLister.nextSibling;
                    }
                    currentNode = currentNode.subNode;
                }
            }
            else{
                System.out.println("Invalid input. Please try again.");
            }
        }
    }
}