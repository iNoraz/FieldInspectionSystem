
package mainapp;


public class PhotoLayer {
    FillStorage storage = new FillStorage();
    PhotoDatabase db = new PhotoDatabase();
    
    public boolean uploadPhoto(String name){
        String link = storage.storeFile(name);
        return db.recordSavePhoto(link);
        
    }

    
}