// Full test 10 — Part 7 (29 single-passage + 25 multiple-passage questions). TEST usage.
@f10_p7_01 p=7 d=2 t=facilities u=TEST
# notice | Notice
Power Outage

Electricity in the building will be shut off on Sunday, June 8, from 6 A.M. to 10 A.M. while electrical panels are upgraded. Please turn off and unplug all computers before leaving on Friday. Thank you for your cooperation.

— Building Services
? What is the purpose of the notice? | reading.purpose |
* To announce a planned power outage
- To report a broken computer
- To introduce new office hours
- To request volunteers
= Cắt điện có kế hoạch.
? What are employees asked to do? | reading.request |
* Unplug their computers
- Work on Sunday
- Bring flashlights
- Leave early on Friday
= Tắt và rút điện máy tính.

@f10_p7_02 p=7 d=3 t=retail u=TEST
# text_message | Text message chain
Kate Lewis [5:10 P.M.]: Hi Tom, a customer wants to know if the blue lamp in the window comes in white.
Tom Becker [5:12 P.M.]: Yes, we have two white ones in the stockroom.
Kate Lewis [5:13 P.M.]: Great. Can you bring one out?
Tom Becker [5:14 P.M.]: Be right there.
? What does the customer want to know? | reading.request | word_repeat
* Whether an item is available in another color
- Whether the lamp in the window is for sale
- Whether the store has blue lamps in stock
- Whether the lamp can be delivered
= Đèn xanh trưng bày có màu trắng không.
? At 5:14 P.M., what does Mr. Becker mean when he writes, "Be right there"? | reading.implied_meaning | implied_meaning
* He will bring an item from the stockroom shortly.
- He is already standing by the window.
- He will help the customer find a blue lamp.
- He is going home for the day.
= Đồng ý mang một chiếc đèn trắng ra.

@f10_p7_03 p=7 d=2 t=events u=TEST
# advertisement | Advertisement
Summer Photography Contest
Theme: "Life in the City"
Open to all amateur photographers
Submit up to three photos by July 31 at citycontest.org
First prize: $500 and a new camera
Winners announced on August 20
? Who can enter the contest? | reading.detail |
* Amateur photographers
- Professional photographers only
- Students only
- City employees
= Nhiếp ảnh nghiệp dư.
? What is the deadline for submissions? | reading.detail |
* July 31
- August 20
- June 30
- August 1
= 31 tháng 7.

@f10_p7_04 p=7 d=3 t=office u=TEST
# email | To: All Employees | From: Martin Cole | Date: February 3 | Subject: Office move update
Dear colleagues,

The move to our new office on Pine Street has been delayed by two weeks due to construction issues. The new moving date is Saturday, March 1.

Please continue to pack your belongings, but keep essential items at your desk until February 28. Moving boxes are available in the storage room.

We apologize for the delay and appreciate your patience.

Martin Cole
Operations Director
? What is the main purpose of the e-mail? | reading.purpose |
* To announce a delay
- To introduce a new director
- To request moving boxes
- To describe the new office
= Thông báo trì hoãn.
? Why was the move delayed? | reading.reason |
* Because of construction problems
- Because of bad weather
- Because of a budget issue
- Because of a staff shortage
= Vấn đề xây dựng.
? The word "issues" in paragraph 1 is closest in meaning to | reading.vocab_in_context | | d=4 | r=1
* problems
- editions
- topics
- releases
= "delayed by two weeks due to construction issues" → do các vấn đề xây dựng → problems.

@f10_p7_05 p=7 d=4 t=finance u=TEST
# form | Expense Report
Employee: Sarah Lin
Department: Sales
Trip: Client visit, Boston (May 5–7)
Airfare: $320
Hotel (2 nights): $360
Meals: $95
Taxi: $45
Total: $820
Manager approval: Pending
? Why did Ms. Lin travel to Boston? | reading.purpose |
* To meet with a customer
- To attend a sales conference
- To interview job candidates
- To visit a branch office
= "Client visit".
? What was the largest expense? | reading.detail | word_repeat
* Accommodation
- Air travel
- Food
- Ground transportation
= Khách sạn $360 > vé máy bay $320.
? What is indicated about the expense report? | reading.inference | inference
* It is waiting for a manager's decision.
- Ms. Lin has already been paid.
- It was rejected because of the taxi fare.
- It covers a three-night hotel stay.
= "Manager approval: Pending". D sai: 2 đêm.

@f10_p7_06 p=7 d=3 t=technology u=TEST
# article | Tech Update
Bright Apps Releases Language Learning Tool

Bright Apps has released a new language learning app called SpeakEasy. The app uses short daily lessons and voice recognition to help users practice speaking. It currently offers Spanish, French, and Japanese, with more languages planned for next year.

The basic version is free, while a premium version with extra features costs $8 per month. More than 100,000 people downloaded the app in its first week.
? What is the article mainly about? | reading.main_idea |
* A new app
- A language school
- A translation service
- A technology company merger
= Ứng dụng học ngôn ngữ.
? What is NOT mentioned as a language currently offered? | reading.not_true |
* German
- Spanish
- French
- Japanese
= Không có tiếng Đức.
? What is indicated about the app? | reading.inference |
* It has been popular.
- It is only for children.
- It costs $8 to download.
- It is available only in Japan.
= 100.000 lượt tải tuần đầu.

@f10_p7_07 p=7 d=3 t=dining u=TEST
# review | Restaurant Review
Bella Vista Pizzeria ★★★★☆
By Daniel Moore

I've eaten at Bella Vista three times now, and the pizza is consistently excellent. — [1] — The crust is thin and crispy, and the ingredients taste fresh. — [2] — The staff are friendly, though service can be slow on busy nights. — [3] — Prices are reasonable, and the outdoor patio is a lovely place to eat in summer. — [4] —
? How many times has Mr. Moore visited the restaurant? | reading.detail |
* Three
- Once
- Twice
- Four
= Ba lần.
? What does Mr. Moore say about the service? | reading.detail |
* It can be slow at times.
- It is always fast.
- It is unfriendly.
- It is expensive.
= Chậm khi đông.
? In which of the positions marked [1], [2], [3], and [4] does the following sentence best belong? "On a Saturday evening, we waited almost forty minutes for our food." | reading.sentence_insertion | sentence_insert | r=1
* [3]
- [1]
- [2]
- [4]
= Ví dụ cho ý "service can be slow on busy nights" ngay trước [3].

@f10_p7_08 p=7 d=5 t=manufacturing u=TEST
# email | To: All Production Staff | From: Henry Ward | Date: August 4 | Subject: Factory tour
Dear team,

Next Wednesday, a group of investors will tour our factory from 10 A.M. to noon. — [1] — Please make sure your work areas are clean and organized.

During the tour, the group will visit the assembly line and the quality control lab. — [2] — Staff in these areas may be asked a few questions about their work.

Please wear your full uniform and safety equipment on that day. — [3] —

Thank you for helping us make a good impression. — [4] —

Henry Ward
Plant Manager
? Why was the e-mail sent? | reading.purpose | word_repeat
* To get employees ready for some visitors
- To introduce new investors to the staff
- To announce changes to the assembly line
- To report problems in the quality control lab
= Nhà đầu tư tham quan nhà máy.
? What is NOT a request in the e-mail? | reading.not_true | not_mentioned
* Preparing a short presentation
- Cleaning work areas
- Wearing a full uniform
- Using safety equipment
= Có: dọn khu làm việc, mặc đồng phục và đồ bảo hộ. Không yêu cầu thuyết trình.
? Who may be asked questions during the tour? | reading.detail |
* Workers on the assembly line
- Staff in the cafeteria
- Office employees
- Warehouse workers
= Nhân viên dây chuyền lắp ráp và phòng QC.
? In which of the positions marked [1], [2], [3], and [4] does the following sentence best belong? "Please answer them clearly and politely." | reading.sentence_insertion | sentence_insert
* [2]
- [1]
- [3]
- [4]
= "them" chỉ "a few questions" ở câu ngay trước [2].

@f10_p7_09 p=7 d=4 t=travel u=TEST
# notice | Hotel Notice
Welcome to the Seaside Inn!
• Breakfast is served in the dining room from 6:30 to 10:00 A.M.
• The swimming pool is open from 8 A.M. to 9 P.M. Towels are available at the front desk.
• Free Wi-Fi is available throughout the hotel. The password is printed on your key card holder.
• Late checkout (until 2 P.M.) can be requested for an additional $25.
? Where is breakfast served? | reading.detail |
* In the dining room
- In guest rooms
- By the pool
- In the lobby
= Phòng ăn.
? Where can guests get towels for the pool? | reading.detail |
* At the front desk
- In their rooms
- At the pool
- In the gym
= Quầy lễ tân.
? Where can guests find the Wi-Fi password? | reading.detail |
* On the key card holder
- At the front desk
- On the TV screen
- In an e-mail
= In trên bao đựng thẻ.
? What is true about late checkout? | reading.inference |
* It requires a fee.
- It is free for all guests.
- It is not available.
- It lasts until 5 P.M.
= Phụ phí $25.

@f10_p7_10 p=7 d=4 t=office u=TEST
# text_message | Online chat discussion
Jason Wu [9:30 A.M.]: The client presentation is at 2 P.M. today. Is everything ready?
Emily Ross [9:32 A.M.]: The slides are done, but the projector in Room 3 isn't working.
Chris Park [9:34 A.M.]: Room 5 has a working projector. It's free this afternoon.
Jason Wu [9:35 A.M.]: Great. Chris, can you book it?
Chris Park [9:37 A.M.]: Already did.
Emily Ross [9:38 A.M.]: I'll let the client know about the room change.
? What problem is mentioned? | reading.problem |
* A projector is broken.
- The slides are not finished.
- The client canceled.
- A room is too small.
= Máy chiếu phòng 3 hỏng.
? At 9:37 A.M., what does Mr. Park mean when he writes, "Already did"? | reading.implied_meaning |
* He has reserved a room.
- He has fixed the projector.
- He has called the client.
- He has finished the slides.
= Đã đặt phòng 5.
? What will Ms. Ross do next? | reading.next_action |
* Inform the client
- Repair the projector
- Revise the slides
- Cancel the presentation
= Báo khách đổi phòng.

// Multiple passages
@f10_p7_11 p=7 d=4 t=events u=TEST
# notice | Event Schedule
Westbrook Library — Author Talk Series (October)
Oct. 4 — Lisa Park: Writing Mystery Novels
Oct. 11 — David Chen: Travel Writing
Oct. 18 — Maria Lopez: Children's Books
Oct. 25 — James Brown: Historical Fiction
All talks begin at 6 P.M. Free admission; seating limited to 50.
Reserve seats at the front desk or by calling 555-0150.
# email | To: Westbrook Library | From: Anna White | Date: October 1 | Subject: Reservation
Hello,

I'd like to reserve two seats for the talk on children's books. My daughter is eight years old and loves reading. Is the talk suitable for children her age?

Thank you,
Anna White
? What is true about all the talks? | reading.detail |
* They start at 6 P.M.
- They require tickets that cost money.
- They are held on Mondays.
- They are about children's books.
= Đều bắt đầu 6 giờ.
? Which talk does Ms. White want to attend? | reading.cross_reference |
* The talk on October 18
- The talk on October 4
- The talk on October 11
- The talk on October 25
= Sách thiếu nhi → 18/10.
? Who will speak at the talk Ms. White wants to attend? | reading.cross_reference |
* Maria Lopez
- Lisa Park
- David Chen
- James Brown
= Maria Lopez.
? What does Ms. White ask about? | reading.request |
* Whether the talk is appropriate for a child
- The cost of the talk
- Parking availability
- The length of the talk
= Có phù hợp trẻ 8 tuổi không.
? In the e-mail, the word "reserve" in paragraph 1 is closest in meaning to | reading.vocab_in_context | | d=4 | r=1
* book
- protect
- delay
- return
= "I'd like to reserve two seats for the talk" → đặt trước hai chỗ → book.

@f10_p7_12 p=7 d=5 t=retail u=TEST
# advertisement | Advertisement
Comfort Living Furniture — Spring Sale
Sofas: 20% off
Beds: 30% off
Dining sets: 25% off
Free delivery within 20 miles on orders over $500.
Sale ends April 30.
# email | To: sales@comfortliving.com | From: Robert Hayes | Date: April 25 | Subject: Order question
Hello,

I'd like to buy the Oakwood bed, which is regularly priced at $900. I live 15 miles from your store. Will delivery be free?

Also, can I pay in monthly installments?

Robert Hayes
? Which items are discounted the most? | reading.detail | word_repeat
* Beds
- Sofas
- Dining sets
- All items equally
= Giường giảm 30%.
? How much will the Oakwood bed cost during the sale? | reading.cross_reference | cross_reference
* $630
- $900
- $720
- $500
= $900 × 70%. C là giảm 20%, D là mức miễn phí giao hàng.
? Will Mr. Hayes qualify for free delivery? | reading.cross_reference | cross_reference
* Yes, because of both his distance and his order total
- No, because he lives more than 20 miles away
- No, because the sale price is under $500
- Yes, but only after the sale ends
= 15 dặm < 20 và $630 > $500.
? What is suggested about Mr. Hayes's order? | reading.inference | inference
* It could be placed before the sale ends.
- It was placed after the sale ended.
- It includes a dining set.
- It has already been delivered.
= E-mail ngày 25/4, sale kết thúc 30/4.
? What else does Mr. Hayes ask about? | reading.request |
* Paying over a period of time
- The color of the bed
- The store's opening hours
- Setting up the bed
= Trả góp hằng tháng.

@f10_p7_13 p=7 d=5 t=hr u=TEST
# notice | Job Posting
Greenfield Bank — Customer Service Representative
Location: Downtown branch
Hours: Full-time, Monday–Friday, 9 A.M.–5 P.M.
Responsibilities: assisting customers with accounts, processing transactions, and answering questions by phone.
Requirements: one year of customer service experience; bilingual applicants (English/Spanish) preferred.
Apply by March 31 at greenfieldbank.com/careers.
# email | To: careers@greenfieldbank.com | From: Daniel Garcia | Date: March 20 | Subject: Customer Service Representative
Dear Hiring Manager,

I am applying for the customer service representative position at your downtown branch. I have worked at a hotel front desk for two years, where I handled guest questions and payments. I am fluent in both English and Spanish.

I am available for an interview at your convenience.

Daniel Garcia
# email | To: Daniel Garcia | From: Greenfield Bank HR | Date: March 24 | Subject: Interview invitation
Dear Mr. Garcia,

Thank you for your application. We would like to invite you to an interview on April 2 at 10 A.M. at our downtown branch. Please bring a copy of your résumé and a form of identification.

Greenfield Bank HR
? What is one responsibility of the position? | reading.detail |
* Processing transactions
- Approving loans
- Managing staff
- Selling insurance
= Xử lý giao dịch.
? What qualification of Mr. Garcia is preferred? | reading.cross_reference |
* His language skills
- His banking experience
- His university degree
- His management experience
= Song ngữ Anh–Tây Ban Nha.
? Where does Mr. Garcia currently work? | reading.detail |
* At a hotel
- At a bank
- At a school
- At a store
= Lễ tân khách sạn.
? In the first e-mail, the word "handled" in paragraph 1 is closest in meaning to | reading.vocab_in_context | | d=4 | r=1
* dealt with
- touched
- carried
- sold
= "where I handled guest questions and payments" → giải quyết câu hỏi và thanh toán của khách → dealt with.
? What is Mr. Garcia asked to bring? | reading.request |
* Identification
- Reference letters
- A certificate
- A photo
= Giấy tờ tùy thân và résumé.

@f10_p7_14 p=7 d=5 t=travel u=TEST
# advertisement | Advertisement
Island Escape Tours — Boat Tours
Morning Snorkel Tour — 9 A.M.–12 P.M. — $70
Sunset Cruise — 5 P.M.–7 P.M. — $55 (includes drinks)
Full-Day Island Tour — 8 A.M.–5 P.M. — $120 (includes lunch)
Children under 10: half price on all tours
Book online for a 10% discount.
# email | To: info@islandescape.com | From: Grace Lee | Date: July 5 | Subject: Booking
Hello,

I'd like to book a tour for my family on July 12: two adults and one child, age 6. We'd like a tour that includes a meal. Could you confirm the price?

Grace Lee
# email | To: Grace Lee | From: Island Escape Tours | Date: July 6 | Subject: RE: Booking
Dear Ms. Lee,

Thank you for your interest. The tour you want is available on July 12. Please note that it will depart at 9 A.M. instead of 8 A.M. that day because of a scheduled boat inspection.

Island Escape Tours
? Which tour includes drinks? | reading.detail |
* Sunset Cruise
- Morning Snorkel Tour
- Full-Day Island Tour
- None
= Du thuyền hoàng hôn.
? Which tour will Ms. Lee most likely book? | reading.cross_reference |
* Full-Day Island Tour
- Morning Snorkel Tour
- Sunset Cruise
- A private tour
= Có bữa trưa.
? How much will Ms. Lee's family pay before any online discount? | reading.cross_reference |
* $300
- $360
- $240
- $270
= 120 × 2 + 60.
? What will be different on July 12? | reading.detail |
* The tour will start later.
- The tour will be shorter.
- Lunch will not be included.
- The price will be higher.
= Khởi hành 9 giờ.
? Why will the schedule change? | reading.reason |
* A boat will be inspected.
- The weather will be bad.
- A guide is unavailable.
- The island is closed.
= Kiểm tra tàu.

@f10_p7_15 p=7 d=5 t=office u=TEST
# email | To: Facilities | From: Jenna Morris | Date: September 2 | Subject: Break room upgrade
Hi,

Our team would like to upgrade the break room. We'd like a new coffee machine and a refrigerator. Our budget is $1,500 in total. The refrigerator should be large enough for 30 people.

Thanks,
Jenna
# form | Appliance Options
Coffee Machines: Basic Brew — $300 | Café Pro — $650
Refrigerators: Compact (for 10 people) — $400 | Standard (for 30 people) — $800 | Large (for 50 people) — $1,100
Free installation on orders over $1,000.
# email | To: Jenna Morris | From: Paul Adams, Facilities | Date: September 4 | Subject: RE: Break room upgrade
Hi Jenna,

I've ordered the better coffee machine and the smallest refrigerator that meets your team's needs. The total is within your budget, and installation will be free. Everything should arrive next week.

Paul
? What does Ms. Morris request? | reading.request |
* New appliances
- A larger break room
- New furniture
- More staff
= Máy pha cà phê và tủ lạnh.
? Which refrigerator did Mr. Adams most likely order? | reading.cross_reference |
* Standard
- Compact
- Large
- None
= Đủ 30 người, nhỏ nhất.
? Which coffee machine did Mr. Adams order? | reading.cross_reference |
* Café Pro
- Basic Brew
- Both
- Neither
= "the better coffee machine".
? What is the total cost of the order? | reading.cross_reference |
* $1,450
- $1,100
- $1,500
- $1,750
= 650 + 800.
? Why will installation be free? | reading.cross_reference |
* The order is over $1,000.
- Ms. Morris is a manager.
- It is a promotion month.
- The items are small.
= $1,450 > $1,000.
