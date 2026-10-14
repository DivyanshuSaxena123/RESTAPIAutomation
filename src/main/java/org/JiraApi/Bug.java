package org.JiraApi;

/*
This is generic create bug json it can vary project to project. The main thing to notice is
"Key" and its value. We get this from "Jira Project Board" and then click on "Project Settings" and then click on "Details"
and there we will get the key of that project. This is the main thing to notice
because if we will not pass correct key then it will not create bug in that project.
*/

public class Bug {
    public static String createBugPayload(){
        return "{\n" +
                "    \"fields\": {\n" +
                "       \"project\":\n" +
                "       {\n" +
                "          \"key\": \"DSJIR\"\n" +
                "       },\n" +
                "       \"summary\": \"Hoots Wings App.\",\n" +
                "       \"issuetype\": {\n" +
                "          \"name\": \"Bug\"\n" +
                "       }\n" +
                "   }\n" +
                "}\n" +
                "\n";
    }
}
