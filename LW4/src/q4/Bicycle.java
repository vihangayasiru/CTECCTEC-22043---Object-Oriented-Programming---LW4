package q4;

import q4.Owner;

public class Bicycle {

    private Owner owner;

    public Bicycle() {
        owner = new Owner();
    }

    public Bicycle(Owner owner) {
        this.owner = owner;
    }

    public Owner getOwner() {
        return owner;
    }

    public void setOwner(Owner owner) {
        this.owner = owner;
    }
}