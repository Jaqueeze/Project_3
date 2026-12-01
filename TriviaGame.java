 import java.io.IOException;
import java.net.URI;
 import java.net.URLEncoder;
 import java.net.http.HttpClient;
 import java.net.http.HttpRequest;
 import java.net.http.HttpResponse;
 import java.nio.charset.StandardCharsets;
 import org.json.JSONArray;
 import org.json.JSONObject;
 import java.util.Iterator; // For iterating over JSON keys
 import java.util.Scanner; 
 import java.util.ArrayList; 
import java.util.HashMap; 

 public class TriviaGame {
    public static String createURL() {
        System.out.println(bar());
        System.out.println("Please select the difficulty level: "); 
         System.out.println(bar());
         System.out.println("Easy"); 
         System.out.println("Medium"); 
         System.out.println("Hard");
         System.out.println(bar());
         Scanner scanner = new Scanner(System.in); 
         String difficulty = scanner.nextLine().toLowerCase(); 
         if (!difficulty.equals("easy") && !difficulty.equals("medium") && !difficulty.equals("hard")) {
             System.out.println("Invalid difficulty level. Please try again.");
             return createURL();
         }
         System.out.println("You selected: " + difficulty);
         System.out.println(bar());
         System.out.println(); 
         System.out.println("Please select a category by typing in the corresponding integer: ");
         System.out.println(bar());
         System.out.println("1. General Knowledge"); // 9
         System.out.println("2. Books"); // 10
         System.out.println("3. Film"); // 11
         System.out.println("4. Music"); // 12
         System.out.println("5. Musicals and Theatres"); // 13
         System.out.println("6. Television"); // 14
         System.out.println("7. Video Games"); // 15
         System.out.println("8. Board Games"); // 16
         System.out.println("9. Science and Nature"); // 17
         System.out.println("10. Computers"); // 18 
         System.out.println("11. Mathematics"); // 19
         System.out.println("12. Mythology"); // 20
         System.out.println("13. Sports");
         System.out.println("14. Celebrities");
         System.out.println("15. Animals");
         System.out.println("16. Vehicles");
         System.out.println("17. Comics");
         System.out.println("18. Gadgets");
         System.out.println("19. Anime"); 
         System.out.println("20. Cartoon and Animation");
         System.out.println(bar());

         int category = scanner.nextInt();
         System.out.println("You selected category: " + category);
         category = numConverter(category);
         System.out.println(bar());
         System.out.println(); 

         System.out.println("How many questions would you like to answer?");
         System.out.println(bar());
         int numQuestions = scanner.nextInt();
         System.out.println(bar());
         System.out.println("You selected: " + numQuestions);
         scanner.nextLine(); // Consume the newline character
         System.out.println(bar());

         String url = "https://opentdb.com/api.php?amount=" + numQuestions + "&category=" + category + "&difficulty=" + difficulty;
         return url; 
    }
    public int startGame() throws IOException, InterruptedException {
        String url = createURL(); 
        Scanner scanner = new Scanner(System.in); 
        System.out.println(url); 
         HttpClient client = HttpClient.newHttpClient();
         HttpRequest request = HttpRequest.newBuilder()
                 .uri(URI.create(url))
                 .build();
         // Check if data was successfully retrieved
         HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
         if (response.statusCode() == 200) {
             System.out.println("Data retrieved successfully!"); 
         } else {
             System.out.println("Failed to retrieve data.");
         }

         JSONObject json = new JSONObject(response.body());
         JSONArray results = json.getJSONArray("results");
         int score = 0; 

         for (int i = 0; i < results.length(); i++) {
             JSONObject question = results.getJSONObject(i);
             System.out.println(question.getString("question"));
             String answer = scanner.nextLine(); 
             answer = answer.toLowerCase().trim(); 
             if (question.getString("correct_answer").toLowerCase().trim().equals(answer)) {
                System.out.println("Correct!");
                 score++;
             }
             else {
                System.out.println("Incorrect. The correct answer is: " + question.getString("correct_answer"));
             }
         }
         return score;
     }
     public boolean continueGame() throws IOException, InterruptedException {
        TriviaGame game = new TriviaGame();
        boolean gameRunning = true; 
        Scanner scanner = new Scanner(System.in); 
        System.out.println("Would you like to continue playing? (yes/no)");
        System.out.println(bar());
        while (gameRunning) {
            String input = scanner.nextLine();
            if (input.equalsIgnoreCase("no")) {
                System.out.println("Thank you for playing!");
                gameRunning = false;
            } else if (input.equalsIgnoreCase("yes")) {
                return gameRunning = true; 
            } else {
                System.out.println("Please enter 'yes' or 'no'.");
            }
        }
        return gameRunning;
     }
    public static String bar() {
        return "-------------------------------------"; 
     }
    public static int numConverter(int num) {
        HashMap<Integer, Integer> converter = new HashMap<>();
        converter.put(1, 9);
        converter.put(2, 10);
        converter.put(3,11);
        converter.put(4, 12);
        converter.put(5, 13);
        converter.put(6, 14);
        converter.put(7, 15);
        converter.put(8, 16);
        converter.put(9, 17);
        converter.put(10, 18);
        converter.put(11, 19);
        converter.put(12, 20);
        converter.put(13, 21);
        converter.put(14, 26);
        converter.put(15, 27);
        converter.put(16, 28);
        converter.put(17, 29); 
        converter.put(18, 30);
        converter.put(19, 31);
        converter.put(20, 32);
        return converter.get(num); 
    }

    public static void main(String[] args) throws Exception {
        TriviaGame game = new TriviaGame();
        boolean gameRunning = true; 
        while (gameRunning) {
            System.out.println("You got " + game.startGame() + " correct answers!");
            gameRunning = game.continueGame(); 
        }
    }
} 