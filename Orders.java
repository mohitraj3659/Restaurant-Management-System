class Orders{
    int ID;
    int quantity;
    int price;
    Orders(int id,int quantity,int price){
        this.ID=id;
        this.quantity=quantity;
        this.price=price;
    }
    int getID(){
        return ID;
    }
    int getQuantity(){
        return quantity;
    }
    int getPrice(){
        return price;
    }
}