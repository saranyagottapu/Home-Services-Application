package com.example.proj1.service;

import java.util.List;
import java.util.Optional;
import java.util.Random;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.proj1.Model.Details;
import com.example.proj1.repository.DetailsRepository;

@Service
public class DetailsService {
    @Autowired
    DetailsRepository dr;

    @Autowired
    WsService ws;
    public Details saveDetails(Details details) {
        return dr.save(details);
    }

    public List<Details> getByUserEmail(String email) {
        return dr.findByUserEmail(email);
    }

    public List<Details> getByWorkerEmail(String email) {
        return dr.findByWorkerEmail(email);
    }

    public void deleteById(Long id) {
        dr.deleteById(id);
    }

    public Details updateStatus(Long id, String status) {
        Details details = dr.findById(id).orElse(null);
        if (details != null) {
            details.setWorkStatus(status);
            return dr.save(details);
        }
        return null;
    }

    public List<Details> getAllBookingsSortedByDate() {
    return dr.findAll(Sort.by(Sort.Direction.DESC, "dateTime"));
}
public String generateOtpAndSend(Long id) {
    Details d = dr.findById(id).orElse(null);
    if (d == null) return "Booking not found";

    String otp = String.valueOf(new Random().nextInt(9000) + 1000); // 4-digit
    d.setOtp(otp);
    d.setOtpVerified(false);

    dr.save(d);

    // Send WhatsApp message to USER
    String msg = "🔐 OTP for your booking confirmation is: " + otp;
    ws.sendMessage(d.getWorkerPhone(), msg); // send to user’s number

    return "OTP sent successfully";
}

public boolean verifyOtp(Long id, String otpInput) {
    Details d = dr.findById(id).orElse(null);
    if (d == null) return false;

    if (otpInput.equals(d.getOtp())) {
        d.setOtpVerified(true);
        dr.save(d);
        return true;
    }
    return false;
}

public Details getById(Long id) {
    return dr.findById(id).orElse(null);
}


    
}

