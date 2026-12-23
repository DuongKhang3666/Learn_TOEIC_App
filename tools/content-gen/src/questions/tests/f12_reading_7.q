// Full test 12 — Part 7 (29 single-passage + 25 multiple-passage questions). TEST usage.
@f12_p7_01 p=7 d=2 t=transportation u=TEST
# notice | Notice
Riverside Station — Platform Change

From May 5 to May 30, all trains to Eastfield will depart from Platform 4 instead of Platform 2 while Platform 2 is being resurfaced. Please allow a few extra minutes to reach Platform 4, which is located at the far end of the station. Elevators are available near the main entrance.
? Why is there a change in platforms? | reading.reason |
* A platform is being repaired.
- A new train line is opening.
- An elevator is out of service.
- The station is being renamed.
= Sân ga 2 đang được làm lại mặt.
? What are passengers advised to do? | reading.request |
* Allow more time
- Use a different station
- Buy tickets in advance
- Take a bus to Eastfield
= Dành thêm vài phút.

@f12_p7_02 p=7 d=3 t=retail u=TEST
# text_message | Text message chain
Ben Archer [3:20 P.M.]: Hi Olivia, a customer is asking whether we can engrave a name on the silver watch she's buying.
Olivia Kent [3:21 P.M.]: We can, but our engraver is off until Monday.
Ben Archer [3:22 P.M.]: She needs it for a birthday on Saturday.
Olivia Kent [3:24 P.M.]: Try Lyle's Jewelry on Front Street. They do same-day engraving, and they've helped us before.
Ben Archer [3:25 P.M.]: Got it. I'll let her know.
? What does the customer want? | reading.request |
* To have a name added to a watch
- To return a watch
- To buy a birthday card
- To have a watch repaired
= Khắc tên lên đồng hồ.
? At 3:22 P.M., what does Mr. Archer most likely mean when he writes, "She needs it for a birthday on Saturday"? | reading.implied_meaning | implied_meaning
* Waiting until Monday is too late.
- The customer will come back on Saturday.
- The watch should be gift-wrapped.
- He will work on Saturday.
= Cần trước thứ Bảy → đợi đến thứ Hai không kịp.

@f12_p7_03 p=7 d=2 t=events u=TEST
# advertisement | Advertisement
Summer Movie Nights at Fairbanks Park

Every Friday in July, 8:30 P.M.
Bring a blanket and enjoy a family film under the stars. Admission is free, and popcorn and drinks will be sold by local vendors. In case of rain, the movie will be shown in the Fairbanks Community Center gym.

This week: The Lighthouse Keeper (rated G)
? What is indicated about the event? | reading.detail |
* There is no charge to attend.
- It takes place every night in July.
- Food is not allowed.
- It is for adults only.
= Vào cửa miễn phí.
? What will happen if it rains? | reading.detail |
* The event will be moved indoors.
- The event will be canceled.
- Tickets will be refunded.
- A different movie will be shown.
= Chiếu trong phòng tập của nhà văn hóa.

@f12_p7_04 p=7 d=3 t=finance u=TEST
# email | To: Sunil Rao | From: Customer Service, Westmark Bank | Date: April 3 | Subject: Your new debit card
Dear Mr. Rao,

Your new debit card was mailed on April 1 and should arrive within five business days. Your current card will continue to work until April 30.

When you receive the new card, please activate it by calling the number on the sticker or by logging in to our mobile app. Once the new card is activated, your old card will stop working immediately.

Westmark Bank
? Why was the e-mail sent? | reading.purpose |
* To inform a customer about a replacement card
- To report suspicious activity
- To request a payment
- To advertise a new app
= Thông báo thẻ mới đã được gửi.
? What will happen when Mr. Rao activates his new card? | reading.detail |
* His old card will no longer work.
- He will receive a gift.
- His account will be upgraded.
- He will be charged a fee.
= Thẻ cũ ngưng hoạt động ngay.

@f12_p7_05 p=7 d=3 t=office u=TEST
# memo | MEMO
To: All Staff
From: Monica Hale, Office Manager
Date: October 6
Subject: Kitchen renovation

The second-floor kitchen will be renovated from October 13 to October 24. — [1] — During this time, the refrigerator and microwave will not be available. — [2] —

Staff may use the kitchen on the fourth floor, which has two microwaves and a large refrigerator. — [3] — Please label any food you store there with your name and the date.

When the work is finished, the second-floor kitchen will have a new dishwasher, more counter space, and a water filter. — [4] — Thank you for your patience.
? What is the purpose of the memo? | reading.purpose |
* To announce a temporary change
- To introduce a new manager
- To ask for volunteers
- To request equipment
= Thông báo bếp tầng 2 sửa chữa.
? What are employees asked to do? | reading.request |
* Mark their food with their names
- Clean the fourth-floor kitchen
- Bring their own microwaves
- Leave the office early
= Ghi tên và ngày lên đồ ăn.
? In which of the positions marked [1], [2], [3], and [4] does the following sentence best belong? "Please remove all personal items from it by October 10." | reading.sentence_insertion | sentence_insert
* [2]
- [1]
- [3]
- [4]
= "it" chỉ tủ lạnh ở câu trước [2]; dọn đồ trước khi sửa.

@f12_p7_06 p=7 d=3 t=health u=TEST
# web_page | Web page
Clearview Dental Clinic — New Patients

We are now accepting new patients at our Maple Street location. Our services include cleanings, fillings, and teeth whitening. We are open Monday through Saturday, with evening hours until 8 P.M. on Tuesdays and Thursdays.

Before your first visit, please complete the patient form on our Web site and bring your insurance card. First-time patients receive a free consultation with one of our dentists.
? What is suggested about the clinic? | reading.inference |
* It has more than one location.
- It is open seven days a week.
- It only accepts patients with insurance.
- It recently moved to Maple Street.
= "at our Maple Street location" → có nhiều cơ sở.
? When can patients visit in the evening? | reading.detail |
* On Tuesdays and Thursdays
- On Mondays and Wednesdays
- On Saturdays
- Every weekday
= Mở đến 8 giờ tối thứ Ba, thứ Năm.
? What do new patients receive? | reading.detail |
* A free consultation
- Free teeth whitening
- A discount on cleanings
- A toothbrush
= Tư vấn miễn phí.

@f12_p7_07 p=7 d=3 t=shipping u=TEST
# invoice | Invoice
Speedway Couriers — Invoice #55210
Customer: Holt Design Studio, 18 Barker Lane
Date: June 12
Service: Same-day delivery, 3 packages — $54.00
Weekend surcharge — $10.00
Insurance (optional) — $6.00
Total due: $70.00
Payment due within 30 days. A late fee of 2% per month applies to overdue balances.
? What is the invoice for? | reading.main_idea |
* A delivery service
- Office furniture
- Design work
- A storage unit
= Dịch vụ chuyển phát trong ngày.
? What is suggested about the delivery? | reading.inference |
* It was made on a weekend.
- It was delivered late.
- It contained fragile items.
- It was sent overseas.
= Có phụ phí cuối tuần.
? What will happen if the invoice is not paid within 30 days? | reading.detail |
* An extra charge will be added.
- The service will be canceled.
- The insurance will expire.
- The packages will be returned.
= Phí trễ 2% mỗi tháng.

@f12_p7_08 p=7 d=4 t=marketing u=TEST
# text_message | Online chat discussion
Yuki Mori [9:15 A.M.]: Morning, team. The printer just called. The posters for the Spring Fair won't be ready until Thursday.
Andre Silva [9:16 A.M.]: Thursday? We wanted to put them up around town on Tuesday.
Yuki Mori [9:17 A.M.]: Their machine broke down. They apologized and offered a 20% discount.
Leah Grant [9:18 A.M.]: The fair is on the 25th, so Thursday still gives us more than a week.
Andre Silva [9:19 A.M.]: I suppose that works. Can we at least post the digital version online today?
Yuki Mori [9:20 A.M.]: Yes, I have the file. I'll share it on our social media accounts this morning.
? What is the problem? | reading.problem |
* Some posters will be late.
- A fair has been canceled.
- A printer charged too much.
- Some posters contain errors.
= Áp phích đến thứ Năm mới xong.
? What did the printer offer? | reading.detail |
* A price reduction
- Free delivery
- Extra posters
- A new design
= Giảm 20%.
? At 9:18 A.M., what does Ms. Grant most likely mean when she writes, "Thursday still gives us more than a week"? | reading.implied_meaning | implied_meaning
* The delay is not a serious problem.
- The fair should be postponed.
- The team needs to work faster.
- The printer should be replaced.
= Vẫn còn hơn một tuần → chậm trễ không nghiêm trọng.
? What will Ms. Mori do this morning? | reading.next_action |
* Post an image online
- Call the printer again
- Put up posters around town
- Change the date of the fair
= Đăng bản kỹ thuật số lên mạng xã hội.

@f12_p7_09 p=7 d=4 t=technology u=TEST
# article | Technology News
Glenford Library Offers Free Tech Help

GLENFORD (February 3) — The Glenford Public Library has launched a free program to help residents with their phones, tablets, and laptops. — [1] — Trained volunteers are available every Wednesday and Saturday from 10 A.M. to 1 P.M. in the library's computer lab.

"Many people, especially older adults, have questions about setting up e-mail or using video calls," said librarian Tessa Moore. — [2] — Since the program began in January, more than 200 residents have taken part.

No appointment is needed, but participants should bring their own devices and any passwords they may need. — [3] — The library is also looking for more volunteers. — [4] — Those interested can apply at the front desk.
? What is the article mainly about? | reading.main_idea |
* A new library service
- The opening of a computer store
- A change in library hours
- A class for librarians
= Chương trình hỗ trợ công nghệ miễn phí.
? According to the article, what should participants bring? | reading.request |
* Their own devices
- A library card
- An appointment confirmation
- A small fee
= Mang thiết bị và mật khẩu của mình.
? How many people have used the program? | reading.detail |
* More than 200
- About 100
- Exactly 50
- Over 1,000
= Hơn 200 người.
? In which of the positions marked [1], [2], [3], and [4] does the following sentence best belong? "Applicants should be comfortable explaining technology to beginners." | reading.sentence_insertion | sentence_insert
* [4]
- [1]
- [2]
- [3]
= Nói về tình nguyện viên, ngay sau câu tuyển thêm tình nguyện viên.

@f12_p7_10 p=7 d=4 t=travel u=TEST
# email | To: Martin Vogel | From: Aurora Travel | Date: August 18 | Subject: Your Iceland tour
Dear Mr. Vogel,

Thank you for booking the five-day Northern Lights Tour with Aurora Travel. Your tour begins on November 9 in Reykjavik. Our guide will meet your group in the lobby of the Harbor Hotel at 8 A.M.

Please note that the weather in November can change quickly. We strongly recommend that you pack warm, waterproof clothing and sturdy shoes. A detailed packing list is attached to this e-mail.

The remaining balance of $850 must be paid by October 1. If you have any questions, please reply to this e-mail.

Best regards,
Aurora Travel
? Why was the e-mail sent? | reading.purpose |
* To give details about a trip
- To cancel a reservation
- To advertise a new tour
- To ask for feedback
= Cung cấp thông tin chuyến đi.
? Where will the tour group meet? | reading.detail |
* In a hotel lobby
- At the airport
- At a travel office
- At a harbor
= Sảnh khách sạn Harbor.
? What is included with the e-mail? | reading.detail |
* A list of items to bring
- A map of Reykjavik
- A hotel receipt
- A weather report
= Danh sách đồ cần mang.
? The word "sturdy" in paragraph 2 is closest in meaning to | reading.vocab_in_context | | d=4
* strong
- fashionable
- light
- expensive
= "pack warm, waterproof clothing and sturdy shoes" → giày chắc chắn → strong.

@f12_p7_11 p=7 d=4 t=dining u=TEST
# menu | Menu
Lantern Bistro — Lunch Specials (Monday–Friday, 11 A.M.–3 P.M.)
Soup and half sandwich — $11
Grilled chicken salad — $13
Vegetable curry with rice — $12
Fish tacos (two) — $14
All specials include a free iced tea. Groups of eight or more: please call ahead.
# email | To: Lantern Bistro | From: Carol Benn | Date: March 11 | Subject: Lunch for our team
Hello,

I'd like to bring my team of ten for lunch next Wednesday at noon to celebrate a colleague's promotion. Several of us don't eat meat or fish, so we were happy to see a vegetarian dish on your specials menu.

Could you let me know whether you can seat us together? Also, would it be possible to bring our own cake?

Thank you,
Carol Benn
? What is indicated about the lunch specials? | reading.detail |
* They come with a drink.
- They are available on weekends.
- They are served until 5 P.M.
- They must be ordered in advance.
= Kèm trà đá miễn phí.
? Why is Ms. Benn planning the lunch? | reading.reason |
* To celebrate a coworker's success
- To welcome a new client
- To thank volunteers
- To hold a training session
= Mừng đồng nghiệp được thăng chức.
? Which dish will some of Ms. Benn's team most likely order? | reading.cross_reference |
* Vegetable curry with rice
- Grilled chicken salad
- Fish tacos
- Soup and half sandwich
= Không ăn thịt, cá → món chay duy nhất.
? Why did Ms. Benn most likely contact the restaurant? | reading.cross_reference |
* Her group is large enough to require advance notice.
- She wants to change the menu.
- She needs a catering service.
- She wants a discount.
= Nhóm 10 người ≥ 8 → phải gọi trước theo thực đơn.
? What does Ms. Benn ask about? | reading.request |
* Bringing a dessert
- Paying by credit card
- Parking near the bistro
- Ordering food to go
= Có được mang bánh riêng không.
~ special, call ahead

@f12_p7_12 p=7 d=5 t=housing u=TEST
# advertisement | Advertisement
Maplewood Movers

Local moves: $120 per hour (two movers and a truck)
Long-distance moves: free estimate
Packing service: $40 per hour per packer
Book at least two weeks in advance to receive 10% off.
Free moving boxes with any booking of four hours or more.
# email | To: info@maplewoodmovers.com | From: Daniel Kerr | Date: May 2 | Subject: Moving on May 24
Hello,

I am moving from a two-bedroom apartment to a house across town on May 24. I expect the move to take about five hours. I would like to book your local moving service for that morning.

I will pack everything myself, so I won't need your packing service. However, I would appreciate any boxes you can provide. Please confirm the booking and let me know the total cost.

Daniel Kerr
? What is NOT offered by Maplewood Movers? | reading.not_true |
* Storage of belongings
- Packing help
- Long-distance moves
- Free estimates
= Không nhắc dịch vụ lưu kho.
? What type of move is Mr. Kerr planning? | reading.cross_reference |
* A local move
- A long-distance move
- An international move
- An office move
= Chuyển trong thành phố → local.
? What is suggested about Mr. Kerr? | reading.cross_reference |
* He will receive a discount.
- He has moved before with Maplewood.
- He needs help packing.
- He is moving to an apartment.
= Đặt ngày 2/5 cho 24/5 → trước hơn hai tuần → giảm 10%.
? Why will Mr. Kerr get free boxes? | reading.cross_reference |
* His move will last more than four hours.
- He booked online.
- He is a new customer.
- He is moving on a weekday.
= Dự kiến 5 giờ ≥ 4 giờ → hộp miễn phí.
? In the e-mail, the word "appreciate" in paragraph 2 is closest in meaning to | reading.vocab_in_context | | d=4
* be grateful for
- increase in value
- understand fully
- pay attention to
= "I would appreciate any boxes you can provide" → biết ơn → be grateful for.
~ estimate, packing

@f12_p7_13 p=7 d=5 t=hr u=TEST
# notice | Job Posting
Sterling Hotel Group — Front Desk Agent (Part-time)

The Sterling Hotel in Oakridge seeks a friendly front desk agent to check guests in and out, answer phone calls, and handle reservations. Shifts are 20–25 hours per week, including some weekends.

Requirements: high school diploma; at least one year of customer service experience; ability to speak a second language is a plus.

Apply online at sterlinghotels.com/careers by June 15.
# email | To: Sterling Hotel HR | From: Amira Haddad | Date: June 9 | Subject: Front Desk Agent application
Dear Hiring Manager,

I am applying for the front desk agent position in Oakridge. For the past two years, I have worked as a cashier at Brightside Market, where I was named Employee of the Month twice. I am fluent in English and Arabic.

I am currently a university student, so I am available on weekday evenings and weekends.

Sincerely,
Amira Haddad
# email | To: Amira Haddad | From: Felix Moreau, Sterling Hotel HR | Date: June 12 | Subject: RE: Front Desk Agent application
Dear Ms. Haddad,

Thank you for your application. We would like to invite you for an interview on June 18 at 2 P.M. with our front office manager, Ms. Clara Wu. Your language skills will be very useful, as many of our guests are international travelers.

Please bring a copy of your diploma to the interview. The hotel is located at 300 Lake Road; free parking is available for visitors.

Best regards,
Felix Moreau
? What is one duty of the position? | reading.detail |
* Making reservations
- Cleaning guest rooms
- Training new staff
- Managing the restaurant
= "handle reservations".
? What is indicated about Ms. Haddad? | reading.cross_reference |
* She meets the experience requirement.
- She has worked at a hotel before.
- She can only work on weekdays.
- She lives on Lake Road.
= 2 năm làm thu ngân > 1 năm kinh nghiệm phục vụ khách.
? What requirement does Ms. Haddad meet that is described as a plus? | reading.cross_reference |
* Speaking a second language
- Having a university degree
- Working weekends
- Having hotel experience
= Nói tiếng Ả Rập → điểm cộng.
? Who will interview Ms. Haddad? | reading.detail |
* The front office manager
- The hotel owner
- Mr. Moreau
- A university professor
= Bà Clara Wu, quản lý lễ tân.
? What is Ms. Haddad asked to bring? | reading.request |
* A copy of an educational document
- A letter of reference
- A parking permit
- Her work schedule
= Bản sao bằng tốt nghiệp.
~ front desk, diploma

@f12_p7_14 p=7 d=5 t=manufacturing u=TEST
# email | To: Purchasing Team | From: Gloria Simms | Date: September 3 | Subject: Packaging supplier
Hi team,

Our contract with our current packaging supplier ends on October 31. Before we renew, I'd like to compare offers from other suppliers. Our main priorities are price and delivery speed, since we often need extra boxes on short notice. We use about 20,000 boxes per month.

Please review the attached quotes and send me your recommendation by Friday.

Gloria
# table | Supplier Quotes
Supplier | Price per 1,000 boxes | Standard delivery | Rush delivery
Boxwell | $310 | 5 days | 2 days
CartonPro | $290 | 7 days | Not available
PackRight | $295 | 4 days | 1 day
Greenline (recycled) | $340 | 6 days | 3 days
# email | To: Gloria Simms | From: Hugo Lane | Date: September 5 | Subject: RE: Packaging supplier
Hi Gloria,

I've reviewed the quotes. CartonPro has the lowest price, but it doesn't offer rush delivery, so it wouldn't meet our needs. I recommend the supplier that offers next-day rush delivery. Its price is only slightly higher than CartonPro's.

I also called them, and they said they could offer an additional 3% discount if we sign a two-year contract.

Hugo
? Why did Ms. Simms write the first e-mail? | reading.purpose |
* To ask for help choosing a supplier
- To announce a new contract
- To complain about late deliveries
- To place a large order
= Nhờ so sánh, đề xuất nhà cung cấp.
? What is suggested about the company? | reading.inference |
* It sometimes needs supplies quickly.
- It uses only recycled materials.
- It has worked with CartonPro before.
- It is reducing its production.
= "need extra boxes on short notice".
? Which supplier does Mr. Lane recommend? | reading.cross_reference |
* PackRight
- Boxwell
- CartonPro
- Greenline
= Giao gấp trong 1 ngày → PackRight.
? According to Mr. Lane, how can the company receive a further discount? | reading.detail |
* By agreeing to a longer contract
- By ordering more boxes
- By paying in advance
- By choosing standard delivery
= Ký hợp đồng hai năm → giảm thêm 3%.
? In the second e-mail, the word "meet" in paragraph 1 is closest in meaning to | reading.vocab_in_context | | d=4
* satisfy
- greet
- join
- gather
= "it wouldn't meet our needs" → đáp ứng → satisfy.
~ rush delivery, quote

@f12_p7_15 p=7 d=5 t=events u=TEST
# web_page | Web page
Westlake Arts Festival — August 9–10

Saturday: Craft market (10 A.M.–6 P.M.), live music on the main stage (2 P.M.–9 P.M.)
Sunday: Craft market (10 A.M.–4 P.M.), children's art workshop (11 A.M.), outdoor theater (3 P.M.)

Vendors: Booth rental is $75 for one day or $120 for both days. Applications close July 15.
# email | To: Westlake Arts Festival | From: Nina Petrova | Date: July 10 | Subject: Booth application
Hello,

I make handmade ceramic bowls and vases, and I would like to rent a booth at your craft market. Unfortunately, I am attending a family event on Saturday, so I can only take part on Sunday.

I have attached my application and photos of my work. Is electricity available at the booths? I would like to use a small light to display my pieces.

Nina Petrova
# email | To: Nina Petrova | From: Sam Ortiz, Festival Coordinator | Date: July 12 | Subject: RE: Booth application
Dear Ms. Petrova,

Thank you for your application. We are pleased to offer you a booth at this year's craft market. Your booth (#22) is located near the children's workshop area, which should bring plenty of visitors.

Electricity is available at a few booths for an extra $15, and booth #22 is one of them. Please send your payment by July 20 to confirm your space.

Best regards,
Sam Ortiz
? What will take place on both days of the festival? | reading.detail |
* A craft market
- A children's workshop
- Live music
- An outdoor play
= Chợ thủ công diễn ra cả hai ngày.
? What does Ms. Petrova make? | reading.detail |
* Pottery
- Jewelry
- Paintings
- Clothing
= Bát và bình gốm làm thủ công.
? How much will Ms. Petrova most likely pay in total? | reading.cross_reference |
* $90
- $75
- $120
- $135
= Một ngày 75 đô + điện 15 đô = 90 đô.
? When will Ms. Petrova's booth be open? | reading.cross_reference |
* From 10 A.M. to 4 P.M. on Sunday
- From 10 A.M. to 6 P.M. on Saturday
- From 2 P.M. to 9 P.M. on Saturday
- From 11 A.M. to 3 P.M. on Sunday
= Chỉ tham gia Chủ nhật → chợ mở 10 giờ đến 16 giờ.
? Why does Mr. Ortiz mention the children's workshop? | reading.reason |
* To suggest that the booth location is a good one
- To invite Ms. Petrova to teach a class
- To explain why the booth costs more
- To ask Ms. Petrova to move her booth
= Gần khu hội thảo thiếu nhi → nhiều khách.
~ booth, ceramic
