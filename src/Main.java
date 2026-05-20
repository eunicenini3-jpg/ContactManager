public class Main {
    public static void main(String [] args) {
        ContactsManager myContactsManager = new ContactsManager();

        Contact myFriend = new Contact();
        myFriend.name = "Eli";
        myFriend.phoneNumber = "05 23 69 78 41";
        myContactsManager.addContact(myFriend);
    }
}

class ContactsManager {
    // Attributs :
    Contact [] myFriends;
    int friendsCount;

    //fonction qui Ajoute les contact
    void addContact(Contact contact){
        myFriends[friendsCount] = contact;
        friendsCount++; }

}
class Contact{
    String name;
    String phoneNumber;
}

