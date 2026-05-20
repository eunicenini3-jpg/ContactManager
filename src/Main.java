public class Main {
    public static void main(String [] args) {
        ContactsManager myContactsManager = new ContactsManager();

        //Contact1
        Contact myFriend1 = new Contact();
        myFriend1.name = "Eli";
        myFriend1.phoneNumber = "05 23 69 78 41";
        // Ajout du contact1
        myContactsManager.addContact(myFriend1);

        //Contact2
        Contact myFriend2 = new Contact();
        myFriend2.name = "Sara";
        myFriend2.phoneNumber = "05 49 70 68 72";
        // Ajout du contact2
        myContactsManager.addContact(myFriend2);

        // Contact3
        Contact myFriend3 = new Contact();
        myFriend3.name = "Nestor";
        myFriend3.phoneNumber = "07 88 55 33 11";
        // Ajout du contact3
        myContactsManager.addContact(myFriend3);

        //Contact4
        Contact myFriend4 = new Contact();
        myFriend4.name = "Yasmine";
        myFriend4.phoneNumber = "01 48 09 33 23";
        // Ajout du contact4
        myContactsManager.addContact(myFriend4);

        //Contact5
        Contact myFriend5 = new Contact();
        myFriend5.name = "Emmanuella";
        myFriend5.phoneNumber = "05 15 02 05 85";
        // Ajout du contact5
        myContactsManager.addContact(myFriend5);

        // Affichage des contacts
        for (int i = 0; i < myContactsManager.friendsCount; i++) {
            System.out.println(

                            myContactsManager.myFriends[i].name +
                            "   " +
                            myContactsManager.myFriends[i].phoneNumber
            );
        }

    }
}

class ContactsManager {
    // Attributs :
    Contact [] myFriends;
    int friendsCount;

    ContactsManager(){
        this.friendsCount = 0;
        this.myFriends = new Contact[500];
    }

    //fonction qui Ajoute les contact
    void addContact(Contact contact){
        myFriends[friendsCount] = contact;
        friendsCount++; }

}
class Contact{
    String name;
    String phoneNumber;
}

