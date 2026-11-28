package bookshow;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class bookshow extends JFrame implements ActionListener {

    CardLayout cl;
    JPanel main;

    Font f = new Font("Arial", Font.BOLD, 25);

    // Registration page
    JTextField t2 = new JTextField(20);
    JTextField t = new JTextField(20);
    JPasswordField t1 = new JPasswordField(20);
    JButton submit = new JButton("Submit");

    // Movie selection page
    JComboBox<String> movies;
    JButton next = new JButton("Next");

    // Seat booking page
    JTextField seatField = new JTextField(15);
    JButton book = new JButton("Book Ticket");

    // Confirmation page
    JLabel result = new JLabel("", JLabel.CENTER);

    String name, user, movieName;
    int seat, price, totalAmount;

    // Login details
    String correctUser = "juoct";
    String correctPassword = "1117";

    public bookshow() {

        setTitle("Movie Booking Management System");
        setSize(900, 600);
       
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        cl = new CardLayout();
        main = new JPanel(cl);

        // =========================
        // PAGE 1: REGISTRATION
        // =========================

        JPanel p1 = new JPanel(null);

        JLabel heading = new JLabel("REGISTRATION FORM");
        p1.setBackground(Color.PINK);
        heading.setFont(new Font("Arial", Font.BOLD, 35));
        heading.setBounds(250, 40, 500, 50);
        p1.add(heading);

        JLabel l2 = new JLabel("Enter Name");
        l2.setFont(f);
        l2.setBounds(150, 150, 250, 40);
        p1.add(l2);

        t2.setBounds(450, 150, 250, 40);
        p1.add(t2);

        JLabel l = new JLabel("Enter Username");
        l.setFont(f);
        l.setBounds(150, 220, 280, 40);
        p1.add(l);

        t.setBounds(450, 220, 250, 40);
        p1.add(t);

        JLabel l1 = new JLabel("Enter Password");
        l1.setFont(f);
        l1.setBounds(150, 290, 280, 40);
        p1.add(l1);

        t1.setBounds(450, 290, 250, 40);
        p1.add(t1);

        submit.setBounds(350, 390, 150, 45);
        p1.add(submit);

        submit.addActionListener(this);

        // =========================
        // PAGE 2: MOVIE SELECTION
        // =========================

        JPanel p2 = new JPanel(null);

        JLabel choice = new JLabel("SELECT YOUR MOVIE");
        choice.setFont(new Font("Arial", Font.BOLD, 35));
        choice.setBounds(250, 70, 450, 50);
        p2.add(choice);

        JLabel movieLabel = new JLabel("Enter Choice");
        movieLabel.setFont(f);
        movieLabel.setBounds(150, 180, 250, 40);
        p2.add(movieLabel);

        String movieList[] = {
            "DHURANDAR - Rs.230",
            "WAR - Rs.250",
            "TOXIC - Rs.300",
            "SPIDERMAN - Rs.380"
        };

        movies = new JComboBox<String>(movieList);
        movies.setBounds(450, 180, 250, 40);
        p2.add(movies);

        next.setBounds(350, 300, 150, 45);
        p2.add(next);

        next.addActionListener(this);

        // =========================
        // PAGE 3: SEAT BOOKING
        // =========================

        JPanel p3 = new JPanel(null);

        JLabel seatHeading = new JLabel("BOOK YOUR SEATS");
        seatHeading.setFont(new Font("Arial", Font.BOLD, 35));
        seatHeading.setBounds(250, 70, 450, 50);
        p3.add(seatHeading);

        JLabel seatLabel = new JLabel("Enter Number of Seats");
        seatLabel.setFont(f);
        seatLabel.setBounds(120, 190, 350, 40);
        p3.add(seatLabel);

        seatField.setBounds(500, 190, 200, 40);
        p3.add(seatField);

        book.setBounds(350, 300, 180, 45);
        p3.add(book);

        book.addActionListener(this);

        // =========================
        // PAGE 4: CONFIRMATION
        // =========================

        JPanel p4 = new JPanel(new BorderLayout());

        JLabel confirmHeading = new JLabel(
            "TICKET BOOKED SUCCESSFULLY",
            JLabel.CENTER
        );

        confirmHeading.setFont(
            new Font("Arial", Font.BOLD, 30)
        );

        p4.add(confirmHeading, BorderLayout.NORTH);

        result.setFont(new Font("Arial", Font.BOLD, 22));
        p4.add(result, BorderLayout.CENTER);

        // Add all pages
        main.add(p1, "page1");
        main.add(p2, "page2");
        main.add(p3, "page3");
        main.add(p4, "page4");

        add(main);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    // =========================
    // BUTTON ACTIONS
    // =========================

    public void actionPerformed(ActionEvent e) {

        // Registration Submit
        if (e.getSource() == submit) {

            name = t2.getText();
            user = t.getText();
            String pass = new String(t1.getPassword());

            if (name.isEmpty() || user.isEmpty() || pass.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this, "Please fill all details"
                );

            } else if (!user.equals(correctUser) ||
                       !pass.equals(correctPassword)) {

                JOptionPane.showMessageDialog(
                    this, "Invalid Username or Password"
                );

            } else {

                cl.show(main, "page2");
            }
        }

        // Movie selection
        else if (e.getSource() == next) {

            int choice = movies.getSelectedIndex();

            switch (choice) {

                case 0:
                    movieName = "DHURANDAR";
                    price = 230;
                    break;

                case 1:
                    movieName = "WAR";
                    price = 250;
                    break;

                case 2:
                    movieName = "TOXIC";
                    price = 300;
                    break;

                case 3:
                    movieName = "SPIDERMAN";
                    price = 380;
                    break;
            }

            cl.show(main, "page3");
        }

        // Seat booking
        else if (e.getSource() == book) {

            try {

                seat = Integer.parseInt(seatField.getText());

                if (seat <= 0) {
                    JOptionPane.showMessageDialog(
                        this, "Enter valid number of seats"
                    );
                    return;
                }

                totalAmount = seat * price;

                // Save booking in MySQL
                String url = "jdbc:mysql://localhost:3306/stud";

                String query =
                    "INSERT INTO customer (name,movieName,seat) VALUES (?, ?, ?)";

                try (
                    Connection c = DriverManager.getConnection(
                        url, "root", "4568Hell@"
                    );

                    PreparedStatement smt =
                        c.prepareStatement(query)
                ) {

                    smt.setString(1, name);
                    smt.setString(2, movieName);
                    smt.setInt(3, seat);

                    smt.executeUpdate();

                    // Display confirmation
                    result.setText(
                        "<html><center>" +
                        "Name : " + name + "<br><br>" +
                        "Movie : " + movieName + "<br><br>" +
                        "Seats : " + seat + "<br><br>" +
                        "Price per Seat : Rs. " + price + "<br><br>" +
                        "Total Amount : Rs. " + totalAmount +
                        "<br><br>Status : CONFIRMED" +
                        "<br><br>Thank You For Booking!" +
                        "</center></html>"
                    );

                    cl.show(main, "page4");

                } catch (SQLException ex) {

                    JOptionPane.showMessageDialog(
                        this,
                        "Database Error: " + ex.getMessage()
                    );
                }

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                    this, "Please enter a valid number of seats"
                );
            }
        }
    }

    public static void main(String args[]) {

        new bookshow();
    }


}
