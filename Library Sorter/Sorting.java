import java.util.Scanner;

public class Node{ 
    //Node class that make up the tree structure of the library.
    //Each node has a type, a subnode, and a next sibling.
    //This tree is similar to a binary tree, however not exactly. Each node can have multiple siblings, but only one subnode.
    String nodeType;
    Node subNode;
    Node nextSibling;
}

public void main(String[] args){
    Node root = new Node();
    root.nodeType = "Library";// Creates the root node of the tree, which is the library itself.
    Scanner scan = new Scanner(System.in);
    System.out.println("Welcome to the library sorter! Press q when you are ready to quit.");
    System.out.println("Please enter the first genre of media you would like to add."); //Acts as the very first genre of media in the library.
    String input = scan.nextLine();
    root.subNode = new Node();
    root.subNode.nodeType = input;
    while (!input.equals("q")){ //begins the sorting process, which will continue until the user quits.
        System.out.println("Press 1 if you would like to add a piece of media to a genre");
        System.out.println("Press 2 if you would like to add a new genre");
        System.out.println("Press 3 if you want to view the library");
        //The code above essentially allows the user to choose what they want to do with the library. 
        //They can add media, add a genre, or view the library.
        input = scan.nextLine();
        if (!input.equals("q")){
            if(input.equals("1")){
            System.out.println("Please enter the genre you would like to add media to.");
            input = scan.nextLine();
            Node currentNode = root.subNode;
                while(currentNode != null){// This loop searches through the tree to find the genre that the user wants to add media to.
                    if(currentNode.nodeType.equals(input)){
                        while(currentNode.nextSibling != null){//This loop goes through to the end of the list of media in that genre, 
                        //The new media can be added to the end.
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
                while(currentNode.subNode != null){ //This loop goes through the list of genres to find the end
                //The new genre gets added to the end.
                    currentNode = currentNode.subNode;
                }
                currentNode.subNode = newNode;
            }
            else if(input.equals("3")){
                Node currentNode = root.subNode;
                while(currentNode != null){ // This loop prints out each genre
                    System.out.println(currentNode.nodeType);
                    Node mediaLister = currentNode.nextSibling;
                    while(mediaLister != null){ //This loop prints out each genre's piece of media.
                        System.out.println(" " + mediaLister.nodeType);
                        mediaLister = mediaLister.nextSibling;
                    }
                    currentNode = currentNode.subNode;
                }
            }
            else{
                System.out.println("Invalid input. Please try again."); //Informs the user of incorrect usage.
            }
        }
    }
}