package org.example;

public class Books {

    // properties for books
    private int id;
    private String isbn;
    private String title;
    private boolean isCheckedout;
    private String checkedOutTo;


    //, boolean isCheckedout, String checkedOutTo?/+

    public Books(int id, String isbn, String title, boolean isCheckedout, String checkedOutTo) {
        this.id = id;
        this.isbn = isbn;
        this.title = title;
        this.isCheckedout = isCheckedout;
        this.checkedOutTo = checkedOutTo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isCheckedout() {
        return isCheckedout;
    }

    public void setCheckedout(boolean checkedout) {
        isCheckedout = checkedout;
    }

    public String getCheckedOutTo() {
        return checkedOutTo;
    }

    public void setCheckedOutTo(String checkedOutTo) {
        this.checkedOutTo = checkedOutTo;
    }



    // when a book is checked out
    //THIS METHOD I CHANGED BASED ON XIOMARA'S HELP/ CODE
    public void checkOut(String name) {
        if (!isCheckedout) {
            isCheckedout = true;
            checkedOutTo = name;
        } else {
            System.out.println("Book is already checked out.");
        }
    }
    //when book is checked in
    public void checkIn(){
        this.checkedOutTo = "";
        this.isCheckedout = false;
    }

    // when books print
    //if b. checked out
    // print

    //when 1 is inpted
}
