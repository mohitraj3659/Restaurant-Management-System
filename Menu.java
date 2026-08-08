class Menu{
    int ID;
    String name;
    int price;
    int stock;
    Menu(int ID,String name,int price,int stock){
        this.ID=ID;
        this.name=name;
        this.price=price;
        this.stock=stock;
    }
    void displayMenu(List<Menu> items){
        for(int i=0;i<items.size();i++){
            System.out.println(ID+" | "+name+" | "+price+" | Stock: "+stock);
        }
    }
    void addItems(int quantity){
        if(quantity>0) stock+=quantity;
        else System.out.println("Invalid Quantity");
    }
    int getID(){
        return ID;
    }
    void displayItem(){
        System.out.println(ID+" | "+name+" | "+price+" | Stock: "+stock);
    }
}