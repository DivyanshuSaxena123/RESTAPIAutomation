package org.LibraryApi;

public class LibraryApiPayload {

    public static  String addBookPayload(String bookName, String bookISBN, String aisle, String authorName) {
        String payload = "{\n" +
                "\"name\":\""+bookName+"\",\n" +
                "\"isbn\":\""+bookISBN+"\",\n" +
                "\"aisle\":\""+aisle+"\",\n" +
                "\"author\":\""+authorName+"\"\n" +
                "}\n";
        return payload;

    }
}
