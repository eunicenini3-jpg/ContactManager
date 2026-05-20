public class Main {
    public static void main(String [] args) {
        ContactsManager myContactsManager = new ContactsManager();
        Contact myFriend = new Contact();
        myFriend.name = "Eli";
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

