package digitalTwin;



import java.util.ArrayDeque;
import java.util.List;
import java.util.Scanner;



public class main {

    public static void main(String[] args) throws Exception {

        csvReader reader = new csvReader();
        
        System.out.println(new java.io.File("telemetry.csv"));
        
        List<telemetry> data =
                reader.readFile("telemetry.csv");

        System.out.println(
                "Records Loaded: " + data.size());

        System.out.println(data.get(0));
        int d=0;
        
        csvPlayer player =
        	    new csvPlayer(data);
        
        ArrayDeque<telemetry> history = new ArrayDeque<>();
        
        while(d<4) {

        	telemetry current =
                    player.getCurrentTelemetry();
        	history.addLast(current);
        	if(history.size()>3) {
        		history.removeFirst();        	}

//            int health =
//                    healthService.calculateHealth(current);
//
//            String status =
//                    healthService.getHealthStatus(health);
//
//            System.out.println("--------------------------------");
//            System.out.println(current);
//
//            System.out.println("Health Score : "
//                    + health);
//
//            System.out.println("Status : "
//                    + status);

            player.next();


        	try {
        		Thread.sleep(1000);
        	}catch(Exception e) {
        		e.printStackTrace();
        	}
        	d++;
        }
       // System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------------------");
         System.out.println("Issue Diagnose........");
         
         issueDiagnose.issue(data.get(0));
         System.out.println();
         System.out.println("Failure Prediction........");
         
         prediction.predict(history);
//         String ask="";
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter 'yes' if you want to ask anything or 'no' : ");
//        ask = sc.nextLine();
         
//         	if(ask.equals("yes"))  if{
//        	 System.out.println("Entered if block");
         System.out.println();
         System.out.println("AI Assistant........");
        	 chatBox.chat(data.get(d-1));
//        	 System.out.println("Exiting if block");
//         }
        // System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------------------");
         //prediction.predict(history);
    }
}

