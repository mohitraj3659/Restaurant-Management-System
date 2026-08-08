class Orders{
    int ID;
    int quantity;
    Orders(int id,int quantity){
        this.ID=id;
        this.quantity=quantity;
    }
    int getID(){
        return ID;
    }
    int getQuantity(){
        return quantity;
    }
}