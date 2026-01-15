public class Magpie2
{
    private String[][] teacherInfo = {
            {"physics", "Mr. S"},
            {"biology", "Ms. Bitgue"},
            {"chemistry", "Ms. Semkin"},
            {"english", "Mr. Foley"},
            {"economics", "Ms. Walker"},
            {"Product Design", "Mr. Langlands"},
            {"math", "Ms. V"}
    };

    private String[] clubs = {
            "Robotics Club",
            "Trojan TV",
            "MSF",
            "Operation Paws",
            "Speech and Debate Club"
    };

    private String[] sports = {
            "Basketball",
            "Soccer",
            "Track and Field",
            "Baseball",
            "Volleyball",
            "Swimming"
    };
    private String[][] sportsInfo = {
            {"Basketball", "there are two teams: Varsity and Junior Varsity", "Coyle"},
            {"Soccer", "there are two teams: Varsity and Junior Varsity", "Enrique"},
            {"Track and Field", "there are two teams: Varsity and Junior Varsity, but everyone practices" +
                    "together.", "Ms. Miller"},
            {"Baseball", "there's usually only Varsity", "Tyler"},
            {"Volleyball", "there are two teams: Varsity and Junior Varsity", "Munro"},
            {"Swimming", "there's only Varsity", "S"}
    };

    public String getGreeting()
    {
        return "Hello! Ask me about teachers, clubs, or sports. I'm your School Support Chat bot!" +
                " Type Bye to exit.";
    }

    public String getResponse(String statement)
    {
        statement = statement.trim();
        if(statement.length() == 0) {
            return "Say something so I can help!";
        }
        else if(statement.equalsIgnoreCase("bye")) {
            return "Goodbye!";
        }
        else if(statement.equalsIgnoreCase("spin the wheel")) {
            return "Someone should have coded this! Continue.";
        }
        String sentence1 = statement.toLowerCase();

        if(sentence1.startsWith("who") && sentence1.contains("teach")) {
            return teacherLookup(sentence1);
        }
        else if(sentence1.contains("club")) {
            return getClubList();
        }
        else if(sentence1.contains("sport") || sentence1.contains("team")){
            return getSportsList();
        }
        else if(findPhrase(statement, "i want", 0) >= 0){
            return transformIWantStatement(statement);
        }
        else if(findPhrase(statement, "don't want to", 0) >= 0){
            return IDontWantToStatement(statement);
        }
        else if(findPhrase(statement, "would you like", 0) >= 0){
            return transformWouldYouLikeStatement(statement);
        }
        for(int i = 0; i < sports.length; i++){

            String aks = sports[i].toLowerCase();
            if( (sentence1.contains(aks) && sentence1.startsWith("who") && sentence1.contains("coach"))  ||
                    (sentence1.contains("information about") && sentence1.contains(aks)) ) {
                return sportsLookup(statement);
            }
        }

        return getRandomResponse();
    }

    private String teacherLookup(String statement)
    {
        for(int i=0;i<=teacherInfo.length;i++)
        {
            if(statement.indexOf(teacherInfo[i][0]) >= 0)
                return "The " + teacherInfo[i][0] + " teacher is " + teacherInfo[i][1] + ".";
        }
        return "I'm not sure who teaches that subject.";
    }

    private String sportsLookupa(String statement)
    {
        String aswer = statement.toLowerCase();
        for(int i = 0; i < sportsInfo.length; i++)
        {
            String sportName = sportsInfo[i][0].toLowerCase();
            if(aswer.indexOf(sportName) >= 0)
            {
                return "For " + sportsInfo[i][0] + ", " + sportsInfo[i][1] + ". One of the coaches for " +
                        sportsInfo[i][0] + " is Coach " + sportsInfo[i][2] + ".";
            }
        }
        return "I'm not sure if we do have this sport being offered.";
    }

    private String sportsLookup(String statement)
    {
        for(int i=0; i<sports.length;i++)
        {
            String ake = sportsInfo[i][0].toLowerCase();
            if(statement.indexOf(ake) >= 0)
            {
                return "For " + sportsInfo[i][0] + ", " + sportsInfo[i][1] + ". One of the coaches for " +
                        sportsInfo[i][0] + " is Coach " + sportsInfo[i][2] + ".";
            }
        }
        return "I'm not sure if we do have this sport being offered.";
    }

    private String getClubList()
    {
        String askw = "Here are some clubs:\n";
        for(String c : clubs)
            askw += "- " + c + "\n";
        return askw;
    }

    private String getSportsList()
    {
        String askw = "Our school has these sports:\n";
        for(String s : sports)
            askw += "- " + s + "\n";
        return askw;
    }

    private String transformIWantStatement(String statement)
    {
        if(statement.endsWith("."))
            statement = statement.substring(0, statement.length()-1);
        int pos = findPhrase(statement, "I want", 0);
        String rest = statement.substring(pos + 6);
        return "I would like" + rest + ", too!";
    }

    private String IDontWantToStatement(String statement)
    {
        int pos = findPhrase(statement, "don't want to", 0);
        String rest = "";
        if(pos >= 0)
            rest = statement.substring(pos + 12);
        return "Why wouldn't you want to " + rest + "?";
    }

    private String transformWouldYouLikeStatement(String statement)
    {
        if(statement.endsWith("?"))
            statement = statement.substring(0, statement.length()-1);
        int pos = findPhrase(statement, "Would you like", 0);
        String rest = statement.substring(pos + 15);
        pos = findPhrase(rest, "with me", 0);
        if(pos >= 0)
            rest = rest.substring(0, pos);
        return "When would you like me" + rest + " with you?";
    }

    private int findPhrase(String statement, String goal,
                           int startPos)
    {
        String phrase = statement.trim().toLowerCase();
        goal = goal.toLowerCase();
        int position = phrase.indexOf(goal, startPos);
        while (position >= 0)
        {
            String before = " ", after = " ";
            if (position > 0)
            {
                before = phrase.substring(position - 1, position);
            }
            if (position + goal.length() < phrase.length())
            {
                after = phrase.substring(position + goal.length(),
                        position + goal.length() + 1);
            }
            if (((before.compareTo("a") < 0) ||
                    (before.compareTo("z") > 0))
                    && ((after.compareTo("a") < 0) ||
                    (after.compareTo("z") > 0)))
            {
                return position;
            }
            position = phrase.indexOf(goal, position + 1);
        }
        return -1;
    }

    private String getRandomResponse()
    {
        final int NUMBER_OF_RESPONSES = 7;
        int whichResponse = (int)(Math.random() * NUMBER_OF_RESPONSES);
        String response = "";
        if(whichResponse == 0) response = "That's interesting. Now tell me what you really want.";
        else if(whichResponse == 1) response = "Okay bruska.";
        else if(whichResponse == 2) response = "Really? That sounds dumb.";
        else if(whichResponse == 3) response = "Can't help you much. Tell me something else.";
        else if(whichResponse == 4) response = "Oh, alright lil bro.";
        else if(whichResponse == 5) response = "Could you explain a bit more? I don't get what you are saying.";
        else if(whichResponse == 6) response = "This is above my payment rate - Charles, 2025";
        return response;
    }
}
