public class Main {
    public static void main(String [] args) {
        ContactsManager myContactsManager = new ContactsManager();

        //Contact1
        Contact myFriend = new Contact();
        myFriend.name = "Eli";
        myFriend.phoneNumber = "05 23 69 78 41";
        // Ajout du contact1
        myContactsManager.addContact(myFriend);

        //Contact2
        myFriend.name = "Sara";
        myFriend.phoneNumber = "05 49 70 68 72";

        // Contact3
        myFriend.name = "Nestor";
        myFriend.phoneNumber = "07 88 55 33 11";

        //Contact4
        myFriend.name = "Yasmine";
        myFriend.phoneNumber = "01 48 09 33 23";

        //Contact5
        myFriend.name = "Emmanuella";
        myFriend.phoneNumber = "05 15 02 05 85";

        // Ajout des contacts
        myContactsManager.addContact(myFriend);
        myContactsManager.addContact(myFriend);
        myContactsManager.addContact(myFriend);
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

