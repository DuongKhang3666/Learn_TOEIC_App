// Full test 6 — Part 7 (29 single-passage + 25 multiple-passage questions). TEST usage.
@f6_p7_01 p=7 d=2 t=office u=TEST
# notice | Notice
Lost and Found

A black leather wallet was found in the second-floor break room on Monday afternoon. If it belongs to you, please visit the security desk in the main lobby. You will be asked to describe the contents before it is returned.

— Building Security
? What is the purpose of the notice? | reading.purpose |
* To report a found item
- To announce a new security desk
- To warn about theft
- To explain a break room rule
= Thông báo nhặt được ví.
? What will the owner need to do? | reading.request |
* Describe what is inside
- Show a receipt
- Fill out a form online
- Pay a small fee
= Mô tả đồ bên trong.

@f6_p7_02 p=7 d=3 t=events u=TEST
# text_message | Text message chain
Tina Moss [1:15 P.M.]: Hi Leo, are the chairs set up in the auditorium for tonight's talk?
Leo Grant [1:18 P.M.]: About half of them. We're short on chairs.
Tina Moss [1:19 P.M.]: There are extra ones in the basement storage room.
Leo Grant [1:20 P.M.]: Great, I'll get some help bringing them up.
? What problem does Mr. Grant mention? | reading.problem | word_repeat
* Some seats are still missing.
- The storage room is locked.
- The talk has been moved to the basement.
- Nobody has signed up for the talk.
= "About half of them. We're short on chairs." C lặp "basement".
? At 1:19 P.M., what does Ms. Moss mean when she writes, "There are extra ones in the basement storage room"? | reading.implied_meaning | implied_meaning | r=1
* Mr. Grant can get more chairs there.
- The talk will be moved to the basement.
- The storage room needs to be cleaned.
- Some chairs need to be repaired.
= Trả lời "We're short on chairs" → bà chỉ chỗ lấy thêm ghế; ông Grant đáp sẽ nhờ người mang lên.

@f6_p7_03 p=7 d=2 t=retail u=TEST
# advertisement | Advertisement
Sparkle Car Wash — Grand Opening!
Visit our new location at 410 River Road.
Opening week special: full-service wash for just $12 (regularly $20).
Open daily, 7 A.M. to 8 P.M.
Loyalty cards available — get your 10th wash free!
? What is being advertised? | reading.main_idea |
* A new car wash
- An auto repair shop
- A gas station
- A parking garage
= Tiệm rửa xe mới.
? What is offered during opening week? | reading.detail |
* A reduced price
- A free wash
- A free loyalty card
- Extended hours
= $12 thay vì $20.

@f6_p7_04 p=7 d=3 t=hr u=TEST
# email | To: All Staff | From: Karen Lee | Date: April 7 | Subject: Volunteer day
Hello everyone,

Our annual volunteer day will take place on Friday, May 9. This year, we will be helping to clean up Lincoln Park and plant new trees. Employees who participate will receive a paid day off.

Lunch and gloves will be provided. Please wear comfortable clothes and closed-toe shoes.

If you would like to join, please reply to this e-mail by April 25.

Karen Lee
Community Relations
? What is the purpose of the e-mail? | reading.purpose |
* To invite staff to a volunteer event
- To announce a company picnic
- To request donations
- To introduce a new park
= Mời tham gia ngày tình nguyện.
? What will participants receive? | reading.detail |
* A paid day off
- A free T-shirt
- A gift card
- A certificate
= Ngày nghỉ có lương.
? What are participants asked to wear? | reading.request |
* Comfortable clothing
- A company uniform
- Gloves from home
- Formal shoes
= Quần áo thoải mái, giày kín mũi.

@f6_p7_05 p=7 d=4 t=finance u=TEST
# form | Invoice
Clearview Window Cleaning
Invoice #2045 — Date: October 3
Customer: Jansen Dental Clinic
Services: Exterior window cleaning (2 floors) — $240
Interior window cleaning — $160
Discount (returning customer, 10%) — −$40
Total due: $360
Payment due within 30 days.
? What type of business is Jansen? | reading.inference | word_repeat
* A medical office
- A window cleaning company
- A painting company
- A furniture store
= "Jansen Dental Clinic". B là Clearview.
? What is indicated about Jansen Dental Clinic? | reading.inference | inference
* It has hired Clearview before.
- It paid the invoice on October 3.
- Its building has three floors.
- It received a 20 percent discount.
= Giảm 10% cho khách quay lại. C sai: 2 tầng.
? By when should the payment be made? | reading.inference | inference
* Early November
- October 3
- Mid-October
- The end of the year
= 30 ngày từ 3/10.

@f6_p7_06 p=7 d=3 t=travel u=TEST
# article | Travel News
New Ferry Service Connects Two Cities

A new high-speed ferry began operating last Monday between Port Allen and Bayview. The trip takes just 45 minutes, compared to nearly two hours by car.

The ferry runs six times a day and can carry up to 300 passengers. Bicycles are allowed at no extra charge. A one-way ticket costs $18, and monthly passes are available for commuters.
? What is the article mainly about? | reading.main_idea |
* A new transportation service
- A road construction project
- A cycling event
- A change in ticket prices
= Tuyến phà mới.
? What is an advantage of the ferry? | reading.detail |
* It is faster than driving.
- It is free for children.
- It runs all night.
- It carries cars.
= 45 phút so với gần hai giờ lái xe.
? The word "carry" in paragraph 2 is closest in meaning to | reading.vocab_in_context | | d=4 | r=1
* transport
- support
- sell
- lift
= "can carry up to 300 passengers" → chở được tối đa 300 hành khách → transport.

@f6_p7_07 p=7 d=3 t=technology u=TEST
# review | Product Review
FlexDesk Standing Desk ★★★★★
Reviewed by Owen Clarke

I've been using the FlexDesk for three months in my home office, and I love it. — [1] — The desk moves smoothly between sitting and standing positions with the push of a button. — [2] — Assembly took about an hour, and the instructions were clear. — [3] — It's more expensive than other models, but the quality is excellent. — [4] — My back pain has improved since I started standing for part of the day.
? Where does Mr. Clarke use the desk? | reading.detail |
* At home
- At a library
- At a school
- At a company office
= Văn phòng tại nhà.
? What does Mr. Clarke say about the desk? | reading.detail |
* It was easy to assemble.
- It is cheaper than other models.
- It is noisy.
- It is too small.
= Lắp ráp một giờ, hướng dẫn rõ.
? In which of the positions marked [1], [2], [3], and [4] does the following sentence best belong? "In fact, I put it together on my own without any help." | reading.sentence_insertion | sentence_insert | r=1
* [3]
- [1]
- [2]
- [4]
= "put it together" nói về việc lắp ráp → đặt ngay sau "Assembly took about an hour, and the instructions were clear" ([3]).

@f6_p7_08 p=7 d=5 t=manufacturing u=TEST
# email | To: Production Staff | From: Alan Brooks | Date: September 2 | Subject: New equipment training
Dear team,

As you know, the new packaging machines will be installed next week. — [1] — All production staff are required to attend a two-hour training session before operating them.

Sessions will be held on September 15, 16, and 17 at 8 A.M. and 2 P.M. in the training room. — [2] — Please sign up for one session using the sheet outside my office.

The machines are faster and safer than our current equipment, and we expect them to increase output by 25 percent. — [3] —

If you have any questions, please speak with your supervisor. — [4] —

Alan Brooks
Plant Manager
? What is the main purpose of the e-mail? | reading.purpose | word_repeat
* To tell employees about a mandatory session
- To ask staff to install new machines
- To announce a change in working hours
- To introduce a new supervisor
= Đào tạo bắt buộc trước khi dùng máy mới.
? How can staff register for training? | reading.detail |
* By signing a list near Mr. Brooks's office
- By e-mailing Mr. Brooks
- By asking a supervisor
- By going to the training room
= "sign up ... using the sheet outside my office". D là nơi học.
? What is NOT stated about the new machines? | reading.not_true | not_mentioned
* They will reduce costs.
- They are safer.
- They work faster.
- They will raise output.
= Có: faster, safer, tăng sản lượng 25%. Không nói về chi phí.
? In which of the positions marked [1], [2], [3], and [4] does the following sentence best belong? "Each session is limited to ten people." | reading.sentence_insertion | sentence_insert
* [2]
- [1]
- [3]
- [4]
= "Each session" nối với câu liệt kê các buổi học ngay trước [2].

@f6_p7_09 p=7 d=4 t=office u=TEST
# notice | Policy Update
Conference Room Booking Policy

To make sure all teams have fair access to meeting space, the following rules take effect on June 1:
• Rooms may be booked up to two weeks in advance.
• Each booking is limited to three hours.
• If a room is not used within 15 minutes of the start time, the booking will be canceled automatically.
• Food is allowed only in Rooms A and B.
Bookings must be made through the online calendar. For assistance, contact the front desk.
? What is the purpose of the notice? | reading.purpose |
* To explain new rules for meeting rooms
- To announce new conference rooms
- To invite staff to a meeting
- To request feedback
= Quy định đặt phòng họp.
? What is the maximum length of a booking? | reading.detail |
* Three hours
- Two hours
- Fifteen minutes
- Two weeks
= Tối đa ba giờ.
? The word "fair" in paragraph 1 is closest in meaning to | reading.vocab_in_context | | d=4 | r=1
* equal
- light
- attractive
- outdoor
= "fair access to meeting space" → quyền sử dụng công bằng → equal.
? What is indicated about food? | reading.inference |
* It is not permitted in some rooms.
- It is provided by the company.
- It must be ordered online.
- It is allowed in all rooms.
= Chỉ được ở phòng A và B.

@f6_p7_10 p=7 d=4 t=retail u=TEST
# text_message | Online chat discussion
Sara Kim [9:02 A.M.]: The new display for the spring collection arrived, but some parts are missing.
Dan Wells [9:04 A.M.]: Which parts?
Sara Kim [9:05 A.M.]: Two of the shelves and the screws.
Rita Chen [9:07 A.M.]: I'll contact the supplier. They should be able to send them by tomorrow.
Dan Wells [9:08 A.M.]: The collection launches Friday, so that's cutting it close.
Rita Chen [9:10 A.M.]: Don't worry. I'll ask for express delivery.
? What problem is being discussed? | reading.problem |
* A delivery is incomplete.
- A collection was canceled.
- A display is too large.
- A supplier went out of business.
= Thiếu bộ phận.
? At 9:08 A.M., what does Mr. Wells mean when he writes, "that's cutting it close"? | reading.implied_meaning |
* There is very little time left.
- The shelves are too narrow.
- The price is too high.
- The supplier is nearby.
= Còn rất ít thời gian.
? What will Ms. Chen do? | reading.next_action |
* Request fast shipping
- Build the display herself
- Postpone the launch
- Buy screws at a store
= Yêu cầu giao nhanh.

// Multiple passages
@f6_p7_11 p=7 d=4 t=events u=TEST
# notice | Event Information
Riverside Book Festival — June 14–15
Saturday: Children's authors, storytelling, and craft tables (10 A.M.–4 P.M.)
Sunday: Fiction and nonfiction author talks (11 A.M.–5 P.M.)
Location: Riverside Park (rain location: City Library)
Admission is free. Book signings require a purchase from the festival bookstore.
# email | To: festival@riversidebooks.org | From: Lucy Hart | Date: June 10 | Subject: Question
Hello,

I'm planning to bring my two children to the festival. They love the author Mark Fielding and are hoping to get his signature on books they already own. Will that be possible?

Also, the forecast says it might rain on Saturday. How will I know if the event moves indoors?

Lucy Hart
? What is NOT mentioned as part of the festival? | reading.not_true |
* A film screening
- Storytelling
- Craft tables
- Author talks
= Không có chiếu phim.
? On which day will Ms. Hart most likely attend? | reading.cross_reference |
* Saturday
- Sunday
- Both days
- Neither day
= Thứ Bảy dành cho trẻ em; cô ấy hỏi về mưa thứ Bảy.
? What is suggested about Mr. Fielding? | reading.inference |
* He writes for children.
- He is the festival organizer.
- He owns the bookstore.
- He lives near the park.
= Con cô ấy yêu thích tác giả này.
? What problem might Ms. Hart's children have? | reading.cross_reference |
* They may not get their books signed.
- They may not be admitted.
- They may have to pay an entrance fee.
- They may be too young to attend.
= Ký tặng chỉ áp dụng sách mua tại hội sách.
? What does Ms. Hart ask about? | reading.request |
* A possible change of location
- Parking availability
- Ticket prices
- The length of the talks
= Hỏi về việc chuyển vào trong nhà.

@f6_p7_12 p=7 d=5 t=hr u=TEST
# notice | Job Posting
Northview Library — Part-Time Library Assistant
Hours: 20 hours per week, including some evenings and Saturdays
Duties: checking books in and out, helping visitors find materials, and organizing shelves.
Requirements: high school diploma; good communication skills. Experience with library software is helpful.
Pay: $17 per hour
Send applications to hr@northviewlibrary.org by March 15.
# email | To: hr@northviewlibrary.org | From: Jacob Moore | Date: March 12 | Subject: Library Assistant
Dear Hiring Committee,

I would like to apply for the library assistant position. I am currently a university student studying history, and I worked in my school library for two years, where I used the same catalog software as your library.

My classes are on weekday mornings, so I am free in the afternoons, evenings, and on weekends. My résumé is attached.

Sincerely,
Jacob Moore
? In the e-mail, the word "position" in paragraph 1 is closest in meaning to | reading.vocab_in_context | | d=4 | r=1
* job
- location
- opinion
- posture
= "apply for the library assistant position" → vị trí công việc → job.
? What is indicated about the position? | reading.inference | inference
* It requires some work outside regular weekday hours.
- It requires a university degree.
- It is for twenty hours a day.
- It is open only to library students.
= "some evenings and Saturdays".
? What qualification does Mr. Moore have that the library considers helpful? | reading.cross_reference | cross_reference
* Familiarity with the library's software
- A degree in history
- Good communication skills
- A high school diploma
= Đã dùng "the same catalog software". C, D là yêu cầu bắt buộc, không phải "helpful".
? Why does Mr. Moore mention his classes? | reading.purpose | inference
* To show he can work the required hours
- To explain why he is applying late
- To request a weekday morning schedule
- To ask for help with his studies
= Rảnh chiều, tối và cuối tuần → hợp lịch làm.
? What is true about Mr. Moore's application? | reading.cross_reference | cross_reference
* It arrived three days before the deadline.
- It arrived on the deadline.
- It was sent by mail.
- It was missing a résumé.
= Gửi 12/3, hạn 15/3.

@f6_p7_13 p=7 d=5 t=travel u=TEST
# email | To: Grand Plaza Hotel | From: Emma Wilson | Date: May 2 | Subject: Group booking
Hello,

I'm organizing a business trip for my team of eight people to Toronto from June 10 to June 13. We'll need eight single rooms and a meeting room for one full day on June 11. Could you send me your group rates?

Thank you,
Emma Wilson
Atlas Marketing
# form | Group Rate Quote
Grand Plaza Hotel — Quote for Atlas Marketing
Single room: $150 per night (group rate for 5+ rooms; regular rate $180)
Meeting room (full day): $400, includes projector and coffee service
Breakfast: included with all group bookings
Free airport shuttle for groups of 6 or more
# email | To: Emma Wilson | From: Grand Plaza Hotel | Date: May 4 | Subject: RE: Group booking
Dear Ms. Wilson,

Thank you for your inquiry. Please find our group rate quote attached. Unfortunately, our meeting room is already reserved on June 11. However, it is available on June 12. Please let us know if this works for you.

Grand Plaza Hotel
? Why did Ms. Wilson write to the hotel? | reading.purpose |
* To ask for prices for a group
- To cancel a reservation
- To complain about a room
- To book a flight
= Hỏi giá phòng theo nhóm.
? How many nights will the team stay? | reading.detail |
* Three
- Two
- Four
- Eight
= 10–13 tháng 6.
? What will Ms. Wilson's team receive for free? | reading.cross_reference |
* Airport transportation
- A meeting room
- Dinner
- Parking
= Nhóm 8 người ≥ 6 → xe đưa đón miễn phí.
? How much will each single room cost per night? | reading.cross_reference |
* $150
- $180
- $400
- $120
= Giá nhóm cho ≥5 phòng.
? What problem does the hotel mention? | reading.problem |
* A room is not available on a requested date.
- The hotel is fully booked.
- The group rate has expired.
- The projector is broken.
= Phòng họp đã được đặt ngày 11.

@f6_p7_14 p=7 d=5 t=retail u=TEST
# advertisement | Advertisement
GreenLeaf Garden Center — Spring Sale
April 1–14
• All flowering plants: 20% off
• Fruit trees: buy one, get one 50% off
• Garden tools: 15% off
Free delivery on orders over $100 within 10 miles.
Members of our Garden Club receive an extra 5% off all purchases.
# form | Receipt
GreenLeaf Garden Center — April 8
2 apple trees ($60 each) — $90 (after promotion)
1 garden hose — $25
Garden Club discount (5%) — −$5.75
Total: $109.25
Delivery: Free
# email | To: GreenLeaf Garden Center | From: Peter Cho | Date: April 10 | Subject: My delivery
Hello,

My order was delivered yesterday, but one of the apple trees has a broken branch. Could someone come to replace it? I live only five miles from your store.

Thank you,
Peter Cho
? How long does the sale last? | reading.detail |
* Two weeks
- One week
- One month
- Ten days
= 1–14 tháng 4.
? What is suggested about Mr. Cho? | reading.cross_reference |
* He is a Garden Club member.
- He bought flowering plants.
- He paid for delivery.
- He visited the store on April 10.
= Được giảm 5% thành viên.
? Why did Mr. Cho receive free delivery? | reading.cross_reference |
* His order was more than $100.
- He is a new customer.
- He lives far away.
- The trees were damaged.
= Tổng $109.25 > $100.
? How much did Mr. Cho save on the apple trees because of the promotion? | reading.cross_reference |
* $30
- $60
- $15
- $5.75
= Mua một cây, cây thứ hai giảm 50% → 120 − 90 = 30.
? What does Mr. Cho request? | reading.request |
* A replacement item
- A refund
- A discount on his next order
- Gardening advice
= Thay cây khác.

@f6_p7_15 p=7 d=5 t=office u=TEST
# email | To: Office Staff | From: Rachel Green | Date: November 3 | Subject: Holiday party
Hi everyone,

This year's holiday party will be on Friday, December 12. We're looking for a restaurant that can host about forty people, ideally within walking distance of the office. Please vote for your favorite option by November 10 using the link below.

Rachel
# form | Restaurant Options
Restaurant — Distance from office — Capacity — Price per person
Bella Roma — 5-minute walk — 30 people — $35
The Golden Dragon — 10-minute walk — 50 people — $40
Harbor Grill — 20-minute drive — 80 people — $45
Spice Garden — 8-minute walk — 45 people — $38
# email | To: Office Staff | From: Rachel Green | Date: November 11 | Subject: Holiday party results
Hi everyone,

Thanks for voting! The most popular choice was Bella Roma, but unfortunately it's too small for our group. So we've booked the restaurant that came in second, which also happens to be the closest of the remaining choices that can fit all of us.

Rachel
? What is the purpose of the first e-mail? | reading.purpose |
* To ask employees to choose a venue
- To announce a party date change
- To request party decorations
- To collect money for a gift
= Bỏ phiếu chọn nhà hàng.
? Which restaurant requires driving? | reading.detail |
* Harbor Grill
- Bella Roma
- The Golden Dragon
- Spice Garden
= 20 phút lái xe.
? Why was Bella Roma not chosen? | reading.cross_reference |
* It cannot hold forty people.
- It is too expensive.
- It is too far away.
- It is closed in December.
= Sức chứa 30 người.
? Which restaurant was most likely booked? | reading.cross_reference |
* Spice Garden
- Bella Roma
- The Golden Dragon
- Harbor Grill
= Gần nhất trong các nơi đủ 40 người → Spice Garden (8 phút).
? How much will the party most likely cost per person? | reading.cross_reference |
* $38
- $35
- $40
- $45
= Giá Spice Garden.
