package robot;
import kareltherobot.*;

public class roomCleaner implements Directions {

    public static void main(String[] args) {

        World.setVisible(true);
        World.setSize(20, 20);
        String wrldName = "finalTestWorld2024.wld";
        World.readWorld(wrldName);
        World.setDelay(0);
        Robot roomba = new Robot(26, 101, East, 0);


        int street = 0;
        int avenue = 0;

        // variables
        int totalBeepers = 0;
        int numberOfPiles = 0;
        int largestPile = 0;
        int largestStreet = 0;
        int largestAvenue = 0;
        int area = 8700;
        boolean cleaning = true;

        while (cleaning == true) {
            int pileSize = 0;
            while (roomba.nextToABeeper() == true) {
                roomba.pickBeeper();
                pileSize++;
            }

            if (pileSize > 0) {
                totalBeepers += pileSize;
                numberOfPiles++;
                if (pileSize > largestPile) {
                    largestPile = pileSize;
                    largestStreet = street;
                    largestAvenue = avenue;
                }
            }
            
            if (roomba.frontIsClear() == true) {
                roomba.move();

                if (roomba.facingEast() == true) {
                    avenue++;
                } else if (roomba.facingWest() == true) {
                    avenue--;
                } else if (roomba.facingNorth() == true) {
                    street++;
                } else if (roomba.facingSouth() == true) {
                    street--;
                }

            } else {
                // End of row
                if (roomba.facingEast() == true) {
                    roomba.turnLeft();
                    if (roomba.frontIsClear() == true) {
                        roomba.move();
                        street++; // north
                        roomba.turnLeft();
                    } else {
                        cleaning = false; 
                    }
                } else if (roomba.facingWest() == true) {
                    roomba.turnLeft();
                    roomba.turnLeft();
                    roomba.turnLeft(); // turn right
                    if (roomba.frontIsClear() == true) {
                        roomba.move();
                        street++; // moving north
                        roomba.turnLeft();
                        roomba.turnLeft();
                        roomba.turnLeft(); // turn right 
                    } else {
                        cleaning = false;
                    }
                }
            }
        }

        double averagePile = 0;
        averagePile = (double) totalBeepers / numberOfPiles;
        double percentDirty = ((double) numberOfPiles / area) * 100;

        System.out.println("Area of room: " + area);
        System.out.println("Number of piles: " + numberOfPiles);
        System.out.println("Total number of beepers: " + totalBeepers);
        System.out.println("Largest pile in terms of (street, avenue): " + largestPile + " at (" + largestStreet + "," + largestAvenue + ")");
        System.out.println("Average pile size: " + averagePile);
        System.out.println("Percent dirty: " + percentDirty + "%");
    }
}

// gg