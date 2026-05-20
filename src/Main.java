public class Main {
    public static void main(String [] args) {
        ContactsManager myContactsManager = new ContactsManager();
        Contact myFriend = new Contact();
        myFriend.name = "Eli";
        myFriend.phoneNumber = "05 23 69 78 41";
    }
}
class ContactsManager {
    // Attributs :
    Contact [] myFriends;

}
class Contact{
    String name;
    String phoneNumber;
}

