public class contactsManager {
    contact[] myFriends; //an array  variable of type contact to store the contacts
    int friendsCount;

    contactsManager(){
        this.friendsCount=0;
        this.myFriends = new contact[500]; //myFriends is an obj so we initialize it using new keyword

     }
 //Methods
    void AddingContact(contact newContact){
       int i =friendsCount; //num of contact currently
       myFriends[i]= newContact; // add the new contact at this position
        friendsCount++; //move the index to the next empty position



    }

    contact searchContact(String SearchName){
        for(int i =0; i<friendsCount;i++) {
            if (myFriends[i].name.equals(SearchName)) {
                return myFriends[i];

            }
        }
       return null;
    }
}
