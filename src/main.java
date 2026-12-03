
import java.util.Random;
import java.util.Scanner;

class Person{
      private String name;
       private int age;
       private String PhoneNumber;
      private int PassportNumber;

      Person( String name,int age, String PhoneNumber,int PassportNumber){
          this.name = name;
          this.age = age;
          this.PhoneNumber = PhoneNumber;
          this.PassportNumber = PassportNumber;
      }

      void PersonDetails(){
          System.out.println("Name = " + name);
          System.out.println("Age = " + age);
          System.out.println("Phone number = " + PhoneNumber);
          System.out.println("PassportNumber = " + PassportNumber);
      }
}
class Passenger extends Person{
      int passengerId;
      String email;

     Passenger(int passengerId,String email,String name,int age, String PhoneNumber,int PassportNumber){
        super(name,age,PhoneNumber, PassportNumber);
         this.passengerId = passengerId;
         this.email = email;
     }

    @Override
    void PersonDetails() {
        super.PersonDetails();
        System.out.println("Passenger Id  = " + passengerId);
        System.out.println("Email  = " + email);
    }
}
class Flight{
   String flightID;
   String flightName;
   String Destination;
   String TotalSeats;

   Flight(String flightID,String flightName,String Destination, String TotalSeats){
       this.flightID = flightID;
       this.flightName = flightName;
       this.Destination = Destination;
       this.TotalSeats = TotalSeats;
   }

   String FlightID(){
        return flightID;
   }
   String FlightName(){
       return flightName;
   }
   String getDestination(){
       return Destination;
   }
   String TotalSeats(){
       return TotalSeats;
   }



}
class Seat{
   private int seatNumber;
   private String seatType;
   private int isBooked;

   Seat(int seatNumber,String seatType,int isBooked){
       this.seatNumber = seatNumber;
       this.seatType = seatType;
       this.isBooked = isBooked;

   }

   int getSeatNumber(){
       return seatNumber;
   }
    String getSeatType(){
        return seatType;
    }
    int getIsBooked(){
       return isBooked;
    }



}
class Reservation  {
    private int bookingId;
    private Passenger passenger;
    private Flight flight;
    private int seatRow;
    private int seatColumn;
    private String seatType;
    private int ticketPrice;
    private String status;

    Reservation(int bookingId, Passenger passenger, Flight flight,
                int seatRow, int seatColumn,
                String seatType, int ticketPrice) {

        this.bookingId = bookingId;
        this.passenger = passenger;
        this.flight = flight;
        this.seatRow = seatRow;
        this.seatColumn = seatColumn;
        this.seatType = seatType;
        this.ticketPrice = ticketPrice;
        this.status = "Booked";
    }

    void displayBookingDetails() {
        System.out.println("Booking ID = " + bookingId);
        System.out.println("Passenger Details:");
        passenger.PersonDetails();

        System.out.println("Flight Name = " + flight.FlightName());
        System.out.println("Destination = " + flight.getDestination());
        System.out.println("Seat Row = " + seatRow);
        System.out.println("Seat Column = " + seatColumn);
        System.out.println("Seat Type = " + seatType);
        System.out.println("Ticket Price = " + ticketPrice);
        System.out.println("Booking Status = " + status);
    }

}

class Airline{
      Reservation[] reservations = new Reservation[10];
      int totalReservation = 0;

      void addReservation(Reservation reservation){
           if(totalReservation<reservations.length){
                reservations[totalReservation] = reservation;
               totalReservation++;
            }
           else {
               System.out.println("Reservation limit reached");
           }

      }


}









public class main {
    public static void main(String[] args) {

        System.out.println("*************************Airline Flight Reservation & Seat Management System***************************");
        Scanner input = new Scanner(System.in);
        String[][] flights = {
                {" FlightID ", " flightName ", " Destination ", " TotalSeats "}
                , {" 101 ", " PK-301 ", " Karachi ", " 16 "}
                , {" 102 ", " PK-405 ", " Lahore ", " 16 "}
                , {" 103 ", " PK-701 ", " Islamabad ", " 16 "}
                , {" 104 ", " PK-220 ", " Dubai ", " 16 "}
        };
        int totalFlights = 4;
        Flight[] flight = new Flight[totalFlights];
        System.out.println();
        for (int row = 1; row < flights.length; row++) {
            int index = row - 1;
            flight[index] = new Flight(flights[row][0].trim(),
                    flights[row][1].trim(),
                    flights[row][2].trim(),
                    flights[row][3].trim());
        }
        System.out.println(" FlightID " + " flightName " + " Destination " + "  TotalSeats ");
        for (int x = 0; x < totalFlights; x++) {
            System.out.println(flight[x].FlightID() + "  " + flight[x].FlightName() + "  " + flight[x].getDestination() + "   " + flight[x].TotalSeats());
        }

        System.out.println();
        System.out.println("******************************************************");
        System.out.println();
        int totalSeats = 16;
        Seat[] seat = new Seat[totalSeats];
        int booked = 0;
        int[][] seat1 = {
                {booked, booked, booked, booked},
                {booked, booked, booked, booked},
                {booked, booked, booked, booked},
                {booked, booked, booked, booked},
        };
        int[][] seat2 = {
                {booked, booked, booked, booked},
                {booked, booked, booked, booked},
                {booked, booked, booked, booked},
                {booked, booked, booked, booked},
        };
        int[][] seat3 = {
                {booked, booked, booked, booked},
                {booked, booked, booked, booked},
                {booked, booked, booked, booked},
                {booked, booked, booked, booked},
        };
        int[][] seat4 = {
                {booked, booked, booked, booked},
                {booked, booked, booked, booked},
                {booked, booked, booked, booked},
                {booked, booked, booked, booked},
        };
        String[] name = new String[10];
        int[] age = new int[10];
        String[] phoneNumber = new String[10];
        String[] email = new String[10];
        int[] passportNumber = new int[10];
        int[] passportID= new int[10];
        Random random = new Random();

        Airline airline = new Airline();
        int t = 0;
          while(t<5){
            System.out.println("*********************PassengerInformation********************");
            System.out.println();
            System.out.print("Enter your name : ");
            name[t] = input.nextLine();
            System.out.print("Enter your age : ");
            age[t] = input.nextInt();
            input.nextLine();
            System.out.print("Enter phone number : ");
            phoneNumber[t] = input.nextLine();
            System.out.print("Enter email : ");
            email[t] = input.nextLine();
            passportNumber[t] = random.nextInt(5);
            System.out.println(" Passport number = " + passportNumber[t]);
            passportID[t] = random.nextInt(10);
            System.out.println("PassportID = " + passportID[t]);

            Passenger passenger = new Passenger(passportID[t],email[t], name[t],age[t],phoneNumber[t],passportNumber[t]);




              while (true) {
                  System.out.print("Search flightName you want to booked seat: ");
                  String choice = input.nextLine();
                  if (choice.equalsIgnoreCase("PK-301")) {
//                      String[] seatType1 = new String[totalSeats];
                      int[] seatNumber1 = new int[totalSeats];
                      int[] seatAvailablities = new int[totalSeats];
//                      int[] ticketPrice1 = new int[totalSeats];
                      int count1 = 0;
                      int countingSeats = 0;
                      //int countingSeatType = 0;
                      int countingSeatAvailablities = 0;
                     // int countTicketPrice1 = 0;
                      for (int row = 0; row < seat1.length; row++) {
                          System.out.print("Row - " + row + "  ");
                          for (int column = 0; column < seat1[row].length; column++) {
                              if (seat1[row][column] == 0) {
                                  count1++;
                                  int num = count1;
                                  System.out.print(num + " Available " + "  ");
                                  if (countingSeats < totalSeats + 1) {
                                      seatNumber1[countingSeats] = num;
                                      countingSeats++;
                                  }

                                  if (countingSeatAvailablities < totalSeats + 1) {
                                      seatAvailablities[countingSeatAvailablities] = seat1[row][column];
                                      countingSeatAvailablities++;
                                  }


                              } else if (seat1[row][column] == 1) {
                                  System.out.print(" Booked " + "  ");
                                  if (countingSeatAvailablities < totalSeats + 1) {
                                      seatAvailablities[countingSeatAvailablities] = seat1[row][column];
                                      countingSeatAvailablities++;
                                  }

                              }

                          }
                          System.out.println();
                      }


                      System.out.print("You want to booked a ticket or not (Yes/No) or Cancel :  ");
                      String ticketBooked = input.nextLine();
                      if (ticketBooked.equalsIgnoreCase("Yes")) {
                          System.out.print("Enter the seat row you want to booked : ");
                          int bookedSeatRow = input.nextInt();
//                             if( bookedSeatRow == 0 ||  bookedSeatRow == 1){
//                               seatType1[bookedSeatRow] = " Business ";
//                             }
//                             else{
//                                 seatType1[bookedSeatRow] = " Economic";
//                             }

                          System.out.print("Enter the seat column you want to booked : ");
                          int bookedSeatColumn = input.nextInt();
                          input.nextLine();
                          boolean isbooked = false;
                          for (int row = 0; row < seat1.length; row++) {
                              for (int column = 0; column < seat1[row].length; column++) {
                                  if (row == bookedSeatRow && column == bookedSeatColumn) {
                                      if (seat1[bookedSeatRow][bookedSeatColumn] == 0) {
                                          seat1[bookedSeatRow][bookedSeatColumn] = 1;
                                          isbooked = true;
                                         String seatType;
                                          int ticketPrice ;
                                          if(bookedSeatRow == 0||bookedSeatRow == 1){
                                              ticketPrice = 8000;
                                              seatType = "Business";
                                          }
                                          else{
                                              ticketPrice = 5000;
                                              seatType = "Economic";
                                          }

                                          Reservation reservations = new Reservation(
                                                  airline.totalReservation + 1,
                                                  passenger, flight[0],bookedSeatRow,bookedSeatColumn,
                                                  seatType, ticketPrice
                                          );
                                          airline.addReservation(reservations);

                                          break;
                                      } else if (seat1[bookedSeatRow][bookedSeatColumn] == 1) {
                                          isbooked = false;
                                          System.out.println("Seat are already booked");
                                      }
                                  }
                              }
                              if (isbooked) {
                                  System.out.println("Your seat are booked successfully");
                                  break;
                              }
                          }
                      } else if (ticketBooked.equalsIgnoreCase("Cancel")) {
                          System.out.print("Enter the seat row you have booked : ");
                          int bookedSeatRow = input.nextInt();
                          System.out.print("Enter the seat column you have booked : ");
                          int bookedSeatColumn = input.nextInt();
                          input.nextLine();
                          boolean isCancelled = false;
                          for (int row = 0; row < seat1.length; row++) {
                              for (int column = 0; column < seat1[row].length; column++) {
                                  if (row == bookedSeatRow && column == bookedSeatColumn) {
                                      if (seat1[row][column] == 1) {
                                          seat1[row][column] = 0;
                                          isCancelled = true;
                                          break;
                                      }
                                  }
                              }
                              if (isCancelled) {
                                  System.out.println("You have cancelled the seat ");
                                  break;
                              }
                          }
                      } else if (ticketBooked.equalsIgnoreCase("No")) {
                          System.out.println("Thankyou !");
                          break;
                      }

                  } else if (choice.equalsIgnoreCase("PK-405")) {
                      String[] seatType2 = new String[totalSeats];
                      int[] seatNumber2 = new int[totalSeats];
                      int[] seatAvailablities2 = new int[totalSeats];
                      int[] ticketPrice2 = new int[totalSeats];
                      int count2 = 0;
                      int countingSeats2 = 0;
                      int countingSeatType2 = 0;
                      int countingSeatAvailablities2 = 0;
                      int countTicketPrice2 = 0;
                      for (int row = 0; row < seat2.length; row++) {
                          System.out.print("Row - " + row + "  ");
                          for (int column = 0; column < seat2[row].length; column++) {
                              if (seat2[row][column] == 0) {
                                  count2++;
                                  int num = count2;
                                  System.out.print(num + " Available " + "  ");
                                  if (countingSeats2 < totalSeats + 1) {
                                      seatNumber2[countingSeats2] = num;
                                      countingSeats2++;
                                  }
                                  if (countingSeatAvailablities2 < totalSeats + 1) {
                                      seatAvailablities2[countingSeatAvailablities2] = seat2[row][column];
                                      countingSeatAvailablities2++;
                                  }
                              } else if (seat2[row][column] == 1) {
                                  System.out.print(" Booked " + "  ");
                                  if (countingSeatAvailablities2 < totalSeats + 1) {
                                      seatAvailablities2[countingSeatAvailablities2] = seat2[row][column];
                                      countingSeatAvailablities2++;
                                  }
                              }

                          }
                          System.out.println();
                      }

                      System.out.print("You want to booked a ticket or not (Yes/No) or Cancel :  ");
                      String ticketBooked = input.nextLine();
                      if (ticketBooked.equalsIgnoreCase("Yes")) {
                          System.out.print("Enter the seat row you want to booked : ");
                          int bookedSeatRow = input.nextInt();
                          System.out.print("Enter the seat column you want to booked : ");
                          int bookedSeatColumn = input.nextInt();
                          input.nextLine();
                          boolean isbooked = false;
                          for (int row = 0; row < seat2.length; row++) {
                              for (int column = 0; column < seat2[row].length; column++) {
                                  if (row == bookedSeatRow && column == bookedSeatColumn) {
                                      if (seat2[bookedSeatRow][bookedSeatColumn] == 0) {
                                          seat2[bookedSeatRow][bookedSeatColumn] = 1;
                                          isbooked = true;
                                          String seatType;
                                          int ticketPrice ;
                                          if(bookedSeatRow == 0||bookedSeatRow == 1){
                                              ticketPrice = 8000;
                                              seatType = "Business";
                                          }
                                          else{
                                              ticketPrice = 5000;
                                              seatType = "Economic";
                                          }

                                          Reservation reservations = new Reservation(
                                                  airline.totalReservation + 1,
                                                  passenger, flight[1],bookedSeatRow,bookedSeatColumn,
                                                  seatType, ticketPrice
                                          );
                                          airline.addReservation(reservations);
                                          break;
                                      } else if (seat2[bookedSeatRow][bookedSeatColumn] == 1) {
                                          isbooked = false;
                                          System.out.println("Seat are already booked");
                                      }
                                  }
                              }
                              if (isbooked) {
                                  System.out.println("Your seat are booked successfully");
                                  break;
                              }
                          }
                      } else if (ticketBooked.equalsIgnoreCase("Cancel")) {
                          System.out.print("Enter the seat row you have booked : ");
                          int bookedSeatRow = input.nextInt();
                          System.out.print("Enter the seat column you have booked : ");
                          int bookedSeatColumn = input.nextInt();
                          input.nextLine();
                          boolean isCancelled = false;
                          for (int row = 0; row < seat2.length; row++) {
                              for (int column = 0; column < seat2[row].length; column++) {
                                  if (row == bookedSeatRow && column == bookedSeatColumn) {
                                      if (seat2[row][column] == 1) {
                                          seat2[row][column] = 0;
                                          isCancelled = true;
                                          break;
                                      }
                                  }
                              }
                              if (isCancelled) {
                                  System.out.println("You have cancelled the seat ");
                                  break;
                              }
                          }

                      }
                      else if (ticketBooked.equalsIgnoreCase("No")) {
                          System.out.println("Thankyou !");
                          break;
                      }
                  } else if (choice.equalsIgnoreCase("PK-701")) {
                      String[] seatType3 = new String[totalSeats];
                      int[] seatNumber3 = new int[totalSeats];
                      int[] seatAvailablities3 = new int[totalSeats];
                      int[] ticketPrice3 = new int[totalSeats];
                      int count3 = 0;
                      int countingSeats3 = 0;
                      int countingSeatType3 = 0;
                      int countingSeatAvailablities3 = 0;
                      int countTicketPrice3 = 0;
                      for (int row = 0; row < seat3.length; row++) {
                          System.out.print("Row - " + row + "  ");
                          for (int column = 0; column < seat3[row].length; column++) {
                              if (seat3[row][column] == 0) {
                                  count3++;
                                  int num = count3;
                                  System.out.print(num + " Available " + "  ");
                                  if (countingSeats3 < totalSeats + 1) {
                                      seatNumber3[countingSeats3] = num;
                                      countingSeats3++;
                                  }
                                  if (countingSeatAvailablities3 < totalSeats + 1) {
                                      seatAvailablities3[countingSeatAvailablities3] = seat3[row][column];
                                      countingSeatAvailablities3++;
                                  }
                              } else if (seat3[row][column] == 1) {
                                  System.out.print(" Booked " + "  ");
                                  if (countingSeatAvailablities3 < totalSeats + 1) {
                                      seatAvailablities3[countingSeatAvailablities3] = seat3[row][column];
                                      countingSeatAvailablities3++;
                                  }
                              }
                          }
                          System.out.println();
                      }

                      System.out.print("You want to booked a ticket or not (Yes/No) or Cancel :  ");
                      String ticketBooked = input.nextLine();
                      if (ticketBooked.equalsIgnoreCase("Yes")) {
                          System.out.print("Enter the seat row you want to booked : ");
                          int bookedSeatRow = input.nextInt();
                          System.out.print("Enter the seat column you want to booked : ");
                          int bookedSeatColumn = input.nextInt();
                          input.nextLine();
                          boolean isbooked = false;
                          for (int row = 0; row < seat3.length; row++) {
                              for (int column = 0; column < seat3[row].length; column++) {
                                  if (row == bookedSeatRow && column == bookedSeatColumn) {
                                      if (seat3[bookedSeatRow][bookedSeatColumn] == 0) {
                                          seat3[bookedSeatRow][bookedSeatColumn] = 1;
                                          isbooked = true;
                                          String seatType;
                                          int ticketPrice ;
                                          if(bookedSeatRow == 0||bookedSeatRow == 1){
                                              ticketPrice = 8000;
                                              seatType = "Business";
                                          }
                                          else{
                                              ticketPrice = 5000;
                                              seatType = "Economic";
                                          }

                                          Reservation reservations = new Reservation(
                                                  airline.totalReservation + 1,
                                                  passenger, flight[1],bookedSeatRow,bookedSeatColumn,
                                                  seatType, ticketPrice
                                          );
                                          airline.addReservation(reservations);
                                          break;
                                      } else if (seat3[bookedSeatRow][bookedSeatColumn] == 1) {
                                          isbooked = false;
                                          System.out.println("Seat are already booked");
                                      }
                                  }
                              }
                              if (isbooked) {
                                  System.out.println("Your seat are booked successfully");
                                  break;
                              }
                          }
                      } else if (ticketBooked.equalsIgnoreCase("Cancel")) {
                          System.out.print("Enter the seat row you have booked : ");
                          int bookedSeatRow = input.nextInt();
                          System.out.print("Enter the seat column you have booked : ");
                          int bookedSeatColumn = input.nextInt();
                          input.nextLine();
                          boolean isCancelled = false;
                          for (int row = 0; row < seat3.length; row++) {
                              for (int column = 0; column < seat3[row].length; column++) {
                                  if (row == bookedSeatRow && column == bookedSeatColumn) {
                                      if (seat3[row][column] == 1) {
                                          seat3[row][column] = 0;
                                          isCancelled = true;
                                          break;
                                      }
                                  }
                              }
                              if (isCancelled) {
                                  System.out.println("You have cancelled the seat ");
                                  break;
                              }
                          }

                      }
                      else if (ticketBooked.equalsIgnoreCase("No")) {
                          System.out.println("Thankyou !");
                          break;
                      }


                  } else if (choice.equalsIgnoreCase("PK-220")) {
                      String[] seatType4 = new String[totalSeats];
                      int[] seatNumber4 = new int[totalSeats];
                      int[] seatAvailablities4 = new int[totalSeats];
                      int[] ticketPrice4 = new int[totalSeats];
                      int count4 = 0;
                      int countingSeats4 = 0;
                      int countingSeatType4 = 0;
                      int countingSeatAvailablities4 = 0;
                      int countTicketPrice4 = 0;

                      for (int row = 0; row < seat4.length; row++) {
                          System.out.print("Row - " + row + "  ");
                          for (int column = 0; column < seat4[row].length; column++) {
                              if (seat4[row][column] == 0) {
                                  count4++;
                                  int num = count4;
                                  System.out.print(num + " Available " + "  ");
                                  if (countingSeats4 < totalSeats + 1) {
                                      seatNumber4[countingSeats4] = num;
                                      countingSeats4++;
                                  }
                                  if (countingSeatAvailablities4 < totalSeats + 1) {
                                      seatAvailablities4[countingSeatAvailablities4] = seat4[row][column];
                                      countingSeatAvailablities4++;
                                  }
                              } else if (seat4[row][column] == 1) {
                                  System.out.print(" Booked " + "  ");
                                  if (countingSeatAvailablities4 < totalSeats + 1) {
                                      seatAvailablities4[countingSeatAvailablities4] = seat4[row][column];
                                      countingSeatAvailablities4++;
                                  }
                              }

                          }
                          System.out.println();
                      }

                      System.out.print("You want to booked a ticket or not (Yes/No) or Cancel :  ");
                      String ticketBooked = input.nextLine();
                      if (ticketBooked.equalsIgnoreCase("Yes")) {
                          System.out.print("Enter the seat row you want to booked : ");
                          int bookedSeatRow = input.nextInt();
                          System.out.print("Enter the seat column you want to booked : ");
                          int bookedSeatColumn = input.nextInt();
                          input.nextLine();
                          boolean isbooked = false;
                          for (int row = 0; row < seat3.length; row++) {
                              for (int column = 0; column < seat3[row].length; column++) {
                                  if (row == bookedSeatRow && column == bookedSeatColumn) {
                                      if (seat4[bookedSeatRow][bookedSeatColumn] == 0) {
                                          seat4[bookedSeatRow][bookedSeatColumn] = 1;
                                          isbooked = true;
                                          String seatType;
                                          int ticketPrice ;
                                          if(bookedSeatRow == 0||bookedSeatRow == 1){
                                              ticketPrice = 8000;
                                              seatType = "Business";
                                          }
                                          else{
                                              ticketPrice = 5000;
                                              seatType = "Economic";
                                          }

                                          Reservation reservations = new Reservation(
                                                  airline.totalReservation + 1,
                                                  passenger, flight[1],bookedSeatRow,bookedSeatColumn,
                                                  seatType, ticketPrice
                                          );
                                          airline.addReservation(reservations);
                                          break;
                                      } else if (seat4[bookedSeatRow][bookedSeatColumn] == 1) {
                                          isbooked = false;
                                          System.out.println("Seat are already booked");
                                      }
                                  }
                              }
                              if (isbooked) {
                                  System.out.println("Your seat are booked successfully");
                                  break;
                              }
                          }
                      } else if (ticketBooked.equalsIgnoreCase("Cancel")) {
                          System.out.print("Enter the seat row you have booked : ");
                          int bookedSeatRow = input.nextInt();
                          System.out.print("Enter the seat column you have booked : ");
                          int bookedSeatColumn = input.nextInt();
                          input.nextLine();
                          boolean isCancelled = false;
                          for (int row = 0; row < seat3.length; row++) {
                              for (int column = 0; column < seat3[row].length; column++) {
                                  if (row == bookedSeatRow && column == bookedSeatColumn) {
                                      if (seat4[row][column] == 1) {
                                          seat4[row][column] = 0;
                                          isCancelled = true;
                                          break;
                                      }
                                  }
                              }
                              if (isCancelled) {
                                  System.out.println("You have cancelled the seat ");
                                  break;
                              }
                          }

                      }
                      else if (ticketBooked.equalsIgnoreCase("No")) {
                          System.out.println("Thankyou !");
                          break;
                      }


                  }
                  t++;
              }

        }
        System.out.println("**********************Booking Details of Passenger*******************");

          for(int j = 0;j< airline.totalReservation;j++){
              System.out.println();
              airline.reservations[j].displayBookingDetails();
          }



    }
}




