# EventEase – UI Flow Design

**Document:** 06_UI_FLOW.md  
**Project:** EventEase – Event Booking and Management System  
**Version:** 1.0  
**Status:** UI Flow Design

---

## 1. UI Overview

EventEase uses React, JavaScript, Bootstrap 5, React Router and Axios.

The application provides separate interfaces for:

1. Public visitors
2. Customers
3. Organizers
4. Administrators

A common login page is used for all roles. After successful authentication, users are redirected according to their backend-assigned role.

### 1.1 Frontend Structure

The frontend uses a type-based folder structure:

- components
- pages
- layouts
- services
- hooks
- context
- routes
- utils

### 1.2 Common Design Principles

- Responsive design for desktop, tablet and mobile.
- Consistent navigation and visual styling.
- Clear form validation and error messages.
- Loading indicators during API requests.
- Confirmation messages for successful operations.
- Accessible buttons, labels and navigation.
- Role-based navigation and protected routes.

---

## 2. Public Visitor Flow

Visitors can explore events without logging in.

### Navigation

Home → Browse Events → Event Details → Login/Register → Booking.

### Public Screens

**Home Page**
- Navigation bar
- Featured events
- Upcoming events
- Event categories
- Search functionality
- Login and registration links

**Browse Events**
- Event cards
- Search by event name
- Filter by category, city, date and price
- Sort by date and price
- Pagination

**Event Details**
- Event title and description
- Event images
- Date and time
- Venue and city
- Ticket categories and prices
- Availability information
- Customer reviews and ratings

---

## 3. Customer UI Flow

### Customer Journey

Home → Browse Events → Event Details → Login/Register → Ticket/Seat Selection → Booking Summary → Payment → Confirmation → My Bookings → QR Ticket → Review.

### Customer Screens

**3.1 Registration**
- Full name
- Email
- Phone number
- Password
- Confirm password

**3.2 Login**
- Email
- Password
- Login button
- Registration link
- Error and validation messages

**3.3 Ticket Selection**
- Select ticket category
- Enter quantity
- Display price and availability
- Proceed to booking

**3.4 Seat Selection**
- Display seat layout
- Show available and blocked seats
- Select available seats
- Display selected seats
- Proceed to booking summary

**3.5 Booking Summary**
- Event information
- Selected tickets or seats
- Quantity
- Price breakdown
- Total amount
- Payment action

**3.6 Payment**
- Razorpay checkout
- Payment success or failure feedback
- Retry payment where permitted

**3.7 Booking Confirmation**
- Booking reference
- Event information
- Booking details
- Payment status
- QR ticket access

**3.8 My Bookings**
- Upcoming bookings
- Previous bookings
- Booking status
- View booking details
- Cancellation request where eligible

**3.9 QR Ticket**
- Display booking QR code
- Booking reference
- Event information
- Check-in status

**3.10 Reviews**
- Rating from 1 to 5
- Comment
- Submit review
- Edit or delete own review

Reviews are available after event completion for eligible customers.

---

## 4. Organizer UI Flow

### Organizer Journey

Registration → Admin Verification → Login → Dashboard → Create Event → Configure Tickets/Seats → Submit for Approval → Track Status → Manage Published Event → Monitor Bookings → QR Check-in.

### Organizer Screens

**4.1 Organizer Registration**
- Full name
- Email
- Phone number
- Password
- Verification status information

**4.2 Organizer Dashboard**
- Total events
- Published events
- Pending approvals
- Total bookings
- Revenue summary
- Upcoming events

**4.3 Event Management**
- Create event
- Edit event
- Save draft
- Submit for approval
- View approval status

**4.4 Event Creation Form**
- Event title
- Description
- Category
- Venue
- City
- Event date
- Start and end time
- Booking deadline
- Event images
- Booking mode

**4.5 Ticket Management**
- Create ticket categories
- Set ticket prices
- Set quantities
- Configure seat layouts when seat selection is enabled
- Monitor availability

**4.6 Booking Management**
- View bookings for own events
- Customer booking details
- Ticket information
- Booking and payment status

**4.7 QR Check-in**
- Scan booking QR
- Validate booking
- Display success or rejection
- Prevent duplicate check-ins

**4.8 Reports**
- Booking statistics
- Revenue summaries
- Ticket availability
- Check-in statistics

**4.9 Event Cancellation**
- Submit cancellation request
- View request status

---

## 5. Admin UI Flow

### Admin Journey

Login → Dashboard → Verify Organizers → Moderate Events → Manage Users → Monitor Bookings and Payments → Review Refunds → Moderate Reviews → Reports → Audit Logs.

### Admin Screens

**5.1 Admin Dashboard**
- Total users
- Total organizers
- Pending organizers
- Total events
- Pending events
- Published events
- Total bookings
- Payment summaries
- Pending refunds

**5.2 Organizer Management**
- View pending applications
- Approve organizers
- Reject organizers
- View organizer details

**5.3 Event Management**
- View submitted events
- Review event