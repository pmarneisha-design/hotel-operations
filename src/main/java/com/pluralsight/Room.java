package com.pluralsight;

public class Room {
    private int numberofBeds;
    private double price;
    private boolean dirty;
    private boolean occupied;

    public boolean isOccupied() {
        return occupied;
    }

    public boolean isDirty() {
        return dirty;
    }

    public double getPrice() {
        return price;
    }

    public int getNumberofBeds() {
        return numberofBeds;
    }

    public Room(boolean occupied, boolean dirty, double price, int numberofBeds) {
        this.occupied = occupied;
        this.dirty = dirty;
        this.price = price;
        this.numberofBeds = numberofBeds;
    }
//a room is only available if its clean and not occupied
    public boolean isAvailable() {
        return !occupied && !dirty;
    }
}


/*public boolean checkIn() {
        if (this.occupied)
            this.dirty = false;
 else {
        return true;
    }

    public boolean checkOut() {
    if (this.occupied) {
        this.dirty = true;
        this.occupied = false;
        return true;
    } else {
        return false;
    }
}

public boolean cleanRoom() {
    if (this.dirty) {

        return true;
    }
}

       //room number and price

       //
   }
*/
}
