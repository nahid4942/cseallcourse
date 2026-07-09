import java.util.Scanner;

public class Train { // Use Solution or Main based on your judge's preference
    
    // Custom class to safely bundle all 4 pieces of data together
    static class Train {
        String fullLine;
        String name;
        String time;
        int originalIndex;

        public Train(String fullLine, String name, String time, int originalIndex) {
            this.fullLine = fullLine;
            this.name = name;
            this.time = time;
            this.originalIndex = originalIndex;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        

        int n = sc.nextInt();
        sc.nextLine();

       
        Train[] trains = new Train[n];

       
        for (int i = 0; i < n; i++) {
            String line = sc.nextLine();
            
            // Format: [Name] [will] [departure] [for] [Destination] [at] [HH:MM]
            String[] parts = line.split(" ");
            
            String name = parts[0];
            String time = parts[6];
            
            // Create the object and store it in our array
            trains[i] = new Train(line, name, time, i);
        }

        // Phase 2: Selection Sort Algorithm
        for (int i = 0; i < n - 1; i++) {
            int best_index = i;

            for (int j = i + 1; j < n; j++) {
                
                // Compare the names alphabetically
                int nameCompare = trains[j].name.compareTo(trains[best_index].name);
                
                // Rule 1: If j's name comes BEFORE best_index's name alphabetically
                if (nameCompare < 0) {
                    best_index = j;
                } 
                // Rule 2 & 3: If the names are exactly the same, we need tie-breakers
                else if (nameCompare == 0) {
                    
                    int timeCompare = trains[j].time.compareTo(trains[best_index].time);
                    
                    // Rule 2: If j's time is LATER (greater) than best_index's time
                    if (timeCompare > 0) {
                        best_index = j;
                    } 
                    // Rule 3: If both names and times are identical, check the original index
                    else if (timeCompare == 0 && trains[j].originalIndex < trains[best_index].originalIndex) {
                        best_index = j;
                    }
                }
            }

            // Perform the object swap if we found a better candidate
            if (best_index != i) {
                Train temp = trains[i];
                trains[i] = trains[best_index];
                trains[best_index] = temp;
            }
        }

        // Phase 3: Fast Output
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append(trains[i].fullLine).append("\n");
        }
        System.out.print(sb.toString());

        sc.close();
    }
}