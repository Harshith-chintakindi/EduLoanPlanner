package com.eduloan.backend.config;

import com.eduloan.backend.entity.College;
import com.eduloan.backend.repository.CollegeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class CollegeDataLoader implements CommandLineRunner {


    private final CollegeRepository collegeRepository;

    public CollegeDataLoader(CollegeRepository collegeRepository) {
        this.collegeRepository = collegeRepository;
    }

    @Override
    public void run(String... args) {

        if (collegeRepository.count() > 0) {
            return;
        }

        loadTamilNaduColleges();
        loadKarnatakaColleges();
        loadKeralaColleges();
        loadTelanganaColleges();
        loadAndhraPradeshColleges();
        loadMaharashtraColleges();
        loadPunjabColleges();
        System.out.println("College master data loaded successfully!");
    }
    private void loadTamilNaduColleges() {

        addCollege("VIT Vellore",
                "Tamil Nadu",
                "Vellore",
                200000.0,
                80000.0,
                15000.0,
                10000.0);

        addCollege("SRM Institute of Science and Technology",
                "Tamil Nadu",
                "Chennai",
                220000.0,
                85000.0,
                15000.0,
                12000.0);

        addCollege("Amrita Vishwa Vidyapeetham",
                "Tamil Nadu",
                "Coimbatore",
                180000.0,
                70000.0,
                12000.0,
                10000.0);

        addCollege("SASTRA University",
                "Tamil Nadu",
                "Thanjavur",
                160000.0,
                65000.0,
                10000.0,
                8000.0);

        addCollege("PSG College of Technology",
                "Tamil Nadu",
                "Coimbatore",
                150000.0,
                60000.0,
                10000.0,
                8000.0);

        addCollege("SSN College of Engineering",
                "Tamil Nadu",
                "Chennai",
                170000.0,
                65000.0,
                10000.0,
                9000.0);

        addCollege("NIT Tiruchirappalli",
                "Tamil Nadu",
                "Tiruchirappalli",
                125000.0,
                55000.0,
                8000.0,
                7000.0);

        addCollege("Thiagarajar College of Engineering",
                "Tamil Nadu",
                "Madurai",
                140000.0,
                55000.0,
                9000.0,
                7000.0);

        addCollege("Kumaraguru College of Technology",
                "Tamil Nadu",
                "Coimbatore",
                155000.0,
                60000.0,
                9000.0,
                7000.0);

        addCollege("Coimbatore Institute of Technology",
                "Tamil Nadu",
                "Coimbatore",
                145000.0,
                55000.0,
                9000.0,
                7000.0);

        addCollege("Anna University CEG",
                "Tamil Nadu",
                "Chennai",
                90000.0,
                45000.0,
                7000.0,
                5000.0);

        addCollege("Government College of Technology",
                "Tamil Nadu",
                "Coimbatore",
                85000.0,
                45000.0,
                7000.0,
                5000.0);

        addCollege("Vel Tech University",
                "Tamil Nadu",
                "Chennai",
                160000.0,
                65000.0,
                10000.0,
                8000.0);

        addCollege("St. Joseph's College of Engineering",
                "Tamil Nadu",
                "Chennai",
                145000.0,
                55000.0,
                9000.0,
                7000.0);

        addCollege("R.M.K Engineering College",
                "Tamil Nadu",
                "Chennai",
                140000.0,
                55000.0,
                9000.0,
                7000.0);

        addCollege("Rajalakshmi Engineering College",
                "Tamil Nadu",
                "Chennai",
                150000.0,
                60000.0,
                9000.0,
                7000.0);

        addCollege("Kongu Engineering College",
                "Tamil Nadu",
                "Erode",
                135000.0,
                50000.0,
                8000.0,
                7000.0);

        addCollege("Bannari Amman Institute of Technology",
                "Tamil Nadu",
                "Erode",
                145000.0,
                55000.0,
                9000.0,
                7000.0);

        addCollege("Easwari Engineering College",
                "Tamil Nadu",
                "Chennai",
                140000.0,
                55000.0,
                9000.0,
                7000.0);

        addCollege("Sri Sivasubramaniya Nadar College",
                "Tamil Nadu",
                "Chennai",
                165000.0,
                65000.0,
                10000.0,
                8000.0);
    }
    private void loadKarnatakaColleges() {

        addCollege("RV College of Engineering","Karnataka","Bengaluru",220000.0,85000.0,15000.0,12000.0);
        addCollege("BMS College of Engineering","Karnataka","Bengaluru",210000.0,80000.0,15000.0,12000.0);
        addCollege("Ramaiah Institute of Technology","Karnataka","Bengaluru",215000.0,85000.0,15000.0,12000.0);
        addCollege("IIIT Bangalore","Karnataka","Bengaluru",350000.0,100000.0,18000.0,15000.0);
        addCollege("Manipal Institute of Technology","Karnataka","Manipal",320000.0,110000.0,18000.0,15000.0);
        addCollege("NIT Surathkal","Karnataka","Mangalore",140000.0,60000.0,10000.0,8000.0);
        addCollege("PES University","Karnataka","Bengaluru",280000.0,95000.0,15000.0,12000.0);
        addCollege("Dayananda Sagar College of Engineering","Karnataka","Bengaluru",180000.0,70000.0,12000.0,10000.0);
        addCollege("Bangalore Institute of Technology","Karnataka","Bengaluru",170000.0,65000.0,12000.0,9000.0);
        addCollege("New Horizon College of Engineering","Karnataka","Bengaluru",180000.0,70000.0,12000.0,10000.0);
        addCollege("JSS Science and Technology University","Karnataka","Mysuru",190000.0,70000.0,12000.0,10000.0);
        addCollege("Siddaganga Institute of Technology","Karnataka","Tumakuru",170000.0,65000.0,12000.0,9000.0);
        addCollege("NIE Mysore","Karnataka","Mysuru",175000.0,65000.0,12000.0,9000.0);
        addCollege("CMR Institute of Technology","Karnataka","Bengaluru",165000.0,65000.0,12000.0,9000.0);
        addCollege("RNS Institute of Technology","Karnataka","Bengaluru",170000.0,65000.0,12000.0,9000.0);
        addCollege("Acharya Institute of Technology","Karnataka","Bengaluru",160000.0,60000.0,10000.0,8000.0);
        addCollege("MVJ College of Engineering","Karnataka","Bengaluru",155000.0,60000.0,10000.0,8000.0);
        addCollege("KLE Technological University","Karnataka","Hubballi",180000.0,70000.0,12000.0,10000.0);
        addCollege("BNM Institute of Technology","Karnataka","Bengaluru",165000.0,65000.0,12000.0,9000.0);
        addCollege("Global Academy of Technology","Karnataka","Bengaluru",150000.0,60000.0,10000.0,8000.0);
    }
    private void loadKeralaColleges() {

        addCollege("NIT Calicut",
                "Kerala",
                "Kozhikode",
                130000.0,
                60000.0,
                10000.0,
                8000.0);

        addCollege("College of Engineering Trivandrum",
                "Kerala",
                "Thiruvananthapuram",
                100000.0,
                50000.0,
                8000.0,
                6000.0);

        addCollege("TKM College of Engineering",
                "Kerala",
                "Kollam",
                120000.0,
                55000.0,
                9000.0,
                7000.0);

        addCollege("Government Engineering College Thrissur",
                "Kerala",
                "Thrissur",
                95000.0,
                50000.0,
                8000.0,
                6000.0);

        addCollege("Rajagiri School of Engineering and Technology",
                "Kerala",
                "Kochi",
                150000.0,
                65000.0,
                10000.0,
                8000.0);

        addCollege("MACE Kothamangalam",
                "Kerala",
                "Kothamangalam",
                110000.0,
                50000.0,
                8000.0,
                6000.0);

        addCollege("SCMS School of Engineering and Technology",
                "Kerala",
                "Kochi",
                140000.0,
                60000.0,
                10000.0,
                8000.0);

        addCollege("Model Engineering College",
                "Kerala",
                "Kochi",
                125000.0,
                55000.0,
                9000.0,
                7000.0);

        addCollege("Federal Institute of Science and Technology",
                "Kerala",
                "Angamaly",
                135000.0,
                60000.0,
                9000.0,
                7000.0);

        addCollege("LBS Institute of Technology for Women",
                "Kerala",
                "Thiruvananthapuram",
                115000.0,
                50000.0,
                8000.0,
                6000.0);

        addCollege("Saintgits College of Engineering",
                "Kerala",
                "Kottayam",
                140000.0,
                60000.0,
                10000.0,
                8000.0);

        addCollege("Mar Baselios College of Engineering",
                "Kerala",
                "Thiruvananthapuram",
                135000.0,
                60000.0,
                9000.0,
                7000.0);

        addCollege("CUSAT School of Engineering",
                "Kerala",
                "Kochi",
                120000.0,
                55000.0,
                9000.0,
                7000.0);

        addCollege("College of Engineering Chengannur",
                "Kerala",
                "Chengannur",
                110000.0,
                50000.0,
                8000.0,
                6000.0);

        addCollege("MEA Engineering College",
                "Kerala",
                "Perinthalmanna",
                125000.0,
                55000.0,
                9000.0,
                7000.0);

        addCollege("Sahrdaya College of Engineering",
                "Kerala",
                "Thrissur",
                130000.0,
                55000.0,
                9000.0,
                7000.0);

        addCollege("Jyothi Engineering College",
                "Kerala",
                "Thrissur",
                125000.0,
                55000.0,
                9000.0,
                7000.0);

        addCollege("Viswajyothi College of Engineering",
                "Kerala",
                "Ernakulam",
                130000.0,
                55000.0,
                9000.0,
                7000.0);

        addCollege("Muthoot Institute of Technology and Science",
                "Kerala",
                "Kochi",
                135000.0,
                60000.0,
                9000.0,
                7000.0);

        addCollege("Ilahia College of Engineering and Technology",
                "Kerala",
                "Muvattupuzha",
                120000.0,
                55000.0,
                8000.0,
                6000.0);
    }
    private void loadTelanganaColleges() {

        addCollege("IIIT Hyderabad",
                "Telangana",
                "Hyderabad",
                450000.0,
                120000.0,
                20000.0,
                15000.0);

        addCollege("JNTUH College of Engineering",
                "Telangana",
                "Hyderabad",
                90000.0,
                50000.0,
                8000.0,
                6000.0);

        addCollege("Chaitanya Bharathi Institute of Technology",
                "Telangana",
                "Hyderabad",
                160000.0,
                65000.0,
                10000.0,
                8000.0);

        addCollege("VNR VJIET",
                "Telangana",
                "Hyderabad",
                170000.0,
                70000.0,
                10000.0,
                8000.0);

        addCollege("CVR College of Engineering",
                "Telangana",
                "Hyderabad",
                165000.0,
                65000.0,
                10000.0,
                8000.0);

        addCollege("Gokaraju Rangaraju Institute of Engineering and Technology",
                "Telangana",
                "Hyderabad",
                160000.0,
                65000.0,
                10000.0,
                8000.0);

        addCollege("Mahatma Gandhi Institute of Technology",
                "Telangana",
                "Hyderabad",
                155000.0,
                60000.0,
                10000.0,
                8000.0);

        addCollege("Vasavi College of Engineering",
                "Telangana",
                "Hyderabad",
                165000.0,
                65000.0,
                10000.0,
                8000.0);

        addCollege("University College of Engineering Osmania University",
                "Telangana",
                "Hyderabad",
                95000.0,
                50000.0,
                8000.0,
                6000.0);

        addCollege("Kakatiya Institute of Technology and Science",
                "Telangana",
                "Warangal",
                145000.0,
                60000.0,
                9000.0,
                7000.0);

        addCollege("NIT Warangal",
                "Telangana",
                "Warangal",
                135000.0,
                60000.0,
                10000.0,
                8000.0);

        addCollege("Anurag University",
                "Telangana",
                "Hyderabad",
                180000.0,
                70000.0,
                12000.0,
                10000.0);

        addCollege("Malla Reddy Engineering College",
                "Telangana",
                "Hyderabad",
                140000.0,
                60000.0,
                9000.0,
                7000.0);

        addCollege("Muffakham Jah College of Engineering and Technology",
                "Telangana",
                "Hyderabad",
                145000.0,
                60000.0,
                9000.0,
                7000.0);

        addCollege("CMR Technical Campus",
                "Telangana",
                "Hyderabad",
                140000.0,
                60000.0,
                9000.0,
                7000.0);

        addCollege("Sreenidhi Institute of Science and Technology",
                "Telangana",
                "Hyderabad",
                155000.0,
                65000.0,
                10000.0,
                8000.0);

        addCollege("Institute of Aeronautical Engineering",
                "Telangana",
                "Hyderabad",
                150000.0,
                60000.0,
                9000.0,
                7000.0);

        addCollege("BV Raju Institute of Technology",
                "Telangana",
                "Narsapur",
                145000.0,
                60000.0,
                9000.0,
                7000.0);

        addCollege("Geethanjali College of Engineering and Technology",
                "Telangana",
                "Hyderabad",
                145000.0,
                60000.0,
                9000.0,
                7000.0);

        addCollege("CMR College of Engineering and Technology",
                "Telangana",
                "Hyderabad",
                140000.0,
                60000.0,
                9000.0,
                7000.0);
    }
    private void loadAndhraPradeshColleges() {

        addCollege("Andhra University College of Engineering",
                "Andhra Pradesh",
                "Visakhapatnam",
                100000.0,
                50000.0,
                8000.0,
                6000.0);

        addCollege("JNTU Kakinada",
                "Andhra Pradesh",
                "Kakinada",
                95000.0,
                50000.0,
                8000.0,
                6000.0);

        addCollege("NIT Andhra Pradesh",
                "Andhra Pradesh",
                "Tadepalligudem",
                135000.0,
                60000.0,
                10000.0,
                8000.0);

        addCollege("IIIT Sri City",
                "Andhra Pradesh",
                "Sri City",
                350000.0,
                100000.0,
                18000.0,
                15000.0);

        addCollege("VIT AP University",
                "Andhra Pradesh",
                "Amaravati",
                200000.0,
                80000.0,
                15000.0,
                10000.0);

        addCollege("SRM University AP",
                "Andhra Pradesh",
                "Amaravati",
                220000.0,
                85000.0,
                15000.0,
                12000.0);

        addCollege("KL University",
                "Andhra Pradesh",
                "Vijayawada",
                190000.0,
                75000.0,
                12000.0,
                10000.0);

        addCollege("GMR Institute of Technology",
                "Andhra Pradesh",
                "Rajam",
                145000.0,
                60000.0,
                9000.0,
                7000.0);

        addCollege("RVR and JC College of Engineering",
                "Andhra Pradesh",
                "Guntur",
                140000.0,
                60000.0,
                9000.0,
                7000.0);

        addCollege("Vignan University",
                "Andhra Pradesh",
                "Guntur",
                175000.0,
                70000.0,
                12000.0,
                9000.0);

        addCollege("Gayatri Vidya Parishad College of Engineering",
                "Andhra Pradesh",
                "Visakhapatnam",
                150000.0,
                65000.0,
                10000.0,
                8000.0);

        addCollege("Shri Vishnu Engineering College for Women",
                "Andhra Pradesh",
                "Bhimavaram",
                140000.0,
                60000.0,
                9000.0,
                7000.0);

        addCollege("Pragati Engineering College",
                "Andhra Pradesh",
                "Surampalem",
                135000.0,
                55000.0,
                9000.0,
                7000.0);

        addCollege("Aditya Engineering College",
                "Andhra Pradesh",
                "Surampalem",
                140000.0,
                60000.0,
                9000.0,
                7000.0);

        addCollege("Anil Neerukonda Institute of Technology and Sciences",
                "Andhra Pradesh",
                "Visakhapatnam",
                145000.0,
                60000.0,
                9000.0,
                7000.0);

        addCollege("Lakireddy Bali Reddy College of Engineering",
                "Andhra Pradesh",
                "Mylavaram",
                145000.0,
                60000.0,
                9000.0,
                7000.0);

        addCollege("Bapatla Engineering College",
                "Andhra Pradesh",
                "Bapatla",
                130000.0,
                55000.0,
                8000.0,
                6000.0);

        addCollege("Velagapudi Ramakrishna Siddhartha Engineering College",
                "Andhra Pradesh",
                "Vijayawada",
                145000.0,
                60000.0,
                9000.0,
                7000.0);

        addCollege("PVPSIT",
                "Andhra Pradesh",
                "Vijayawada",
                135000.0,
                55000.0,
                8000.0,
                6000.0);

        addCollege("Gudlavalleru Engineering College",
                "Andhra Pradesh",
                "Gudlavalleru",
                130000.0,
                55000.0,
                8000.0,
                6000.0);
    }
    private void loadMaharashtraColleges() {

        addCollege("VJTI",
                "Maharashtra",
                "Mumbai",
                110000.0,
                60000.0,
                10000.0,
                8000.0);

        addCollege("COEP Technological University",
                "Maharashtra",
                "Pune",
                120000.0,
                60000.0,
                10000.0,
                8000.0);

        addCollege("ICT Mumbai",
                "Maharashtra",
                "Mumbai",
                130000.0,
                65000.0,
                10000.0,
                8000.0);

        addCollege("Walchand College of Engineering",
                "Maharashtra",
                "Sangli",
                120000.0,
                55000.0,
                9000.0,
                7000.0);

        addCollege("Pune Institute of Computer Technology",
                "Maharashtra",
                "Pune",
                180000.0,
                70000.0,
                12000.0,
                9000.0);

        addCollege("MIT World Peace University",
                "Maharashtra",
                "Pune",
                220000.0,
                85000.0,
                15000.0,
                12000.0);

        addCollege("Vishwakarma Institute of Technology",
                "Maharashtra",
                "Pune",
                175000.0,
                70000.0,
                12000.0,
                9000.0);

        addCollege("Cummins College of Engineering for Women",
                "Maharashtra",
                "Pune",
                165000.0,
                65000.0,
                10000.0,
                8000.0);

        addCollege("DJ Sanghvi College of Engineering",
                "Maharashtra",
                "Mumbai",
                190000.0,
                75000.0,
                12000.0,
                10000.0);

        addCollege("KJ Somaiya College of Engineering",
                "Maharashtra",
                "Mumbai",
                200000.0,
                80000.0,
                12000.0,
                10000.0);

        addCollege("Fr. Conceicao Rodrigues College of Engineering",
                "Maharashtra",
                "Mumbai",
                170000.0,
                65000.0,
                10000.0,
                8000.0);

        addCollege("Sardar Patel Institute of Technology",
                "Maharashtra",
                "Mumbai",
                180000.0,
                70000.0,
                12000.0,
                9000.0);

        addCollege("Army Institute of Technology",
                "Maharashtra",
                "Pune",
                160000.0,
                65000.0,
                10000.0,
                8000.0);

        addCollege("Bharati Vidyapeeth College of Engineering",
                "Maharashtra",
                "Pune",
                155000.0,
                60000.0,
                10000.0,
                8000.0);

        addCollege("YCCE",
                "Maharashtra",
                "Nagpur",
                145000.0,
                60000.0,
                9000.0,
                7000.0);

        addCollege("Government College of Engineering Amravati",
                "Maharashtra",
                "Amravati",
                110000.0,
                50000.0,
                8000.0,
                6000.0);

        addCollege("Government College of Engineering Aurangabad",
                "Maharashtra",
                "Aurangabad",
                110000.0,
                50000.0,
                8000.0,
                6000.0);

        addCollege("Ramrao Adik Institute of Technology",
                "Maharashtra",
                "Navi Mumbai",
                170000.0,
                65000.0,
                10000.0,
                8000.0);

        addCollege("Thadomal Shahani Engineering College",
                "Maharashtra",
                "Mumbai",
                180000.0,
                70000.0,
                12000.0,
                9000.0);

        addCollege("Sinhgad College of Engineering",
                "Maharashtra",
                "Pune",
                150000.0,
                60000.0,
                9000.0,
                7000.0);
    }
    private void loadPunjabColleges() {

        addCollege("Thapar Institute of Engineering and Technology",
                "Punjab",
                "Patiala",
                320000.0,
                110000.0,
                18000.0,
                15000.0);

        addCollege("Punjab Engineering College",
                "Punjab",
                "Chandigarh",
                140000.0,
                60000.0,
                10000.0,
                8000.0);

        addCollege("Dr B R Ambedkar National Institute of Technology",
                "Punjab",
                "Jalandhar",
                135000.0,
                60000.0,
                10000.0,
                8000.0);

        addCollege("Chandigarh University",
                "Punjab",
                "Mohali",
                220000.0,
                85000.0,
                15000.0,
                12000.0);

        addCollege("Lovely Professional University",
                "Punjab",
                "Phagwara",
                200000.0,
                80000.0,
                15000.0,
                10000.0);

        addCollege("Guru Nanak Dev Engineering College",
                "Punjab",
                "Ludhiana",
                140000.0,
                60000.0,
                9000.0,
                7000.0);

        addCollege("UIET Panjab University",
                "Punjab",
                "Chandigarh",
                145000.0,
                65000.0,
                10000.0,
                8000.0);

        addCollege("Chitkara University",
                "Punjab",
                "Rajpura",
                210000.0,
                85000.0,
                15000.0,
                12000.0);

        addCollege("Punjab Technical University",
                "Punjab",
                "Kapurthala",
                120000.0,
                55000.0,
                9000.0,
                7000.0);

        addCollege("DAV Institute of Engineering and Technology",
                "Punjab",
                "Jalandhar",
                135000.0,
                55000.0,
                9000.0,
                7000.0);

        addCollege("Baba Banda Singh Bahadur Engineering College",
                "Punjab",
                "Fatehgarh Sahib",
                130000.0,
                55000.0,
                9000.0,
                7000.0);

        addCollege("Global Institute of Management and Emerging Technologies",
                "Punjab",
                "Amritsar",
                125000.0,
                50000.0,
                8000.0,
                6000.0);

        addCollege("Amritsar College of Engineering and Technology",
                "Punjab",
                "Amritsar",
                130000.0,
                55000.0,
                9000.0,
                7000.0);

        addCollege("Rayat Bahra University",
                "Punjab",
                "Mohali",
                170000.0,
                70000.0,
                12000.0,
                9000.0);

        addCollege("CGC Landran",
                "Punjab",
                "Mohali",
                160000.0,
                65000.0,
                10000.0,
                8000.0);

        addCollege("Shaheed Bhagat Singh State University",
                "Punjab",
                "Ferozepur",
                125000.0,
                55000.0,
                9000.0,
                7000.0);

        addCollege("Giani Zail Singh Campus College of Engineering",
                "Punjab",
                "Bathinda",
                120000.0,
                55000.0,
                9000.0,
                7000.0);

        addCollege("I K Gujral Punjab Technical University",
                "Punjab",
                "Kapurthala",
                125000.0,
                55000.0,
                9000.0,
                7000.0);

        addCollege("Sant Longowal Institute of Engineering and Technology",
                "Punjab",
                "Longowal",
                130000.0,
                60000.0,
                10000.0,
                8000.0);

        addCollege("Gulzar Group of Institutes",
                "Punjab",
                "Ludhiana",
                120000.0,
                50000.0,
                8000.0,
                6000.0);
    }

    private void addCollege(
            String name,
            String state,
            String city,
            Double tuition,
            Double hostel,
            Double books,
            Double misc) {

        College college = new College();

        college.setCollegeName(name);
        college.setState(state);
        college.setCity(city);
        college.setTuitionFee(tuition);
        college.setHostelFee(hostel);
        college.setBooksFee(books);
        college.setMiscFee(misc);

        collegeRepository.save(college);
    }


}
