// Full test 9 — Part 7 (29 single-passage + 25 multiple-passage questions). TEST usage.
@f9_p7_01 p=7 d=2 t=dining u=TEST
# notice | Notice
Kitchen Closed for Cleaning

The employee cafeteria kitchen will be closed on Friday, April 18, for a deep cleaning. Sandwiches and salads will be available in the lobby from 11:30 A.M. to 1:30 P.M. Normal service will resume on Monday.

— Cafeteria Management
? Why will the kitchen be closed? | reading.reason |
* For cleaning
- For a holiday
- For renovations
- For an inspection
= Vệ sinh tổng thể.
? What will be available in the lobby? | reading.detail |
* Cold food
- Hot meals
- Coffee only
- Desserts only
= Bánh mì và salad.

@f9_p7_02 p=7 d=3 t=office u=TEST
# text_message | Text message chain
Lily Chen [8:45 A.M.]: Hi Mark, I forgot my access card at home. Can you let me into the building?
Mark Davis [8:47 A.M.]: Sure. I'm at my desk. Give me two minutes.
Lily Chen [8:48 A.M.]: Thanks! I'm at the side entrance.
Mark Davis [8:49 A.M.]: On my way.
? What problem does Ms. Chen have? | reading.problem | word_repeat
* She left an item she needs at home.
- She lost her phone.
- The side entrance is locked for repairs.
- Mr. Davis has her access card.
= Quên thẻ ra vào ở nhà.
? At 8:49 A.M., what does Mr. Davis mean when he writes, "On my way"? | reading.implied_meaning | implied_meaning
* He is going to let Ms. Chen in.
- He is driving to the office.
- He will bring her card from home.
- He is heading to a meeting.
= Anh đang ra cửa bên để mở cửa cho cô.

@f9_p7_03 p=7 d=2 t=events u=TEST
# advertisement | Advertisement
Riverside Jazz Night
Friday, June 6, 8 P.M.
Featuring the Blue Notes Quartet
Riverside Hall, 120 Main Street
Tickets: $25 in advance, $30 at the door
Students with ID: $15
Buy online at riversidehall.com
? What is being advertised? | reading.main_idea |
* A concert
- A dance class
- A play
- A film festival
= Đêm nhạc jazz.
? How can people save money? | reading.detail |
* By buying tickets in advance
- By coming early
- By attending in a group
- By paying in cash
= Mua trước $25.

@f9_p7_04 p=7 d=3 t=hr u=TEST
# email | To: Rachel Green | From: Steven Clark | Date: July 1 | Subject: Performance review
Dear Rachel,

Your annual performance review is scheduled for Thursday, July 10, at 2 P.M. in my office. Before the meeting, please complete the self-assessment form attached to this e-mail and return it to me by July 7.

During the review, we will discuss your achievements over the past year and set goals for the coming year.

Best regards,
Steven Clark
Sales Director
? Why was the e-mail sent? | reading.purpose |
* To schedule a review
- To offer a promotion
- To request a report
- To announce a meeting room change
= Lên lịch đánh giá.
? What is Ms. Green asked to do? | reading.request |
* Complete a form
- Prepare a presentation
- Call Mr. Clark
- Book a room
= Hoàn thành phiếu tự đánh giá.
? What will be discussed during the review? | reading.detail |
* Future goals
- A new salary
- Client complaints
- Office moves
= Đặt mục tiêu năm tới.

@f9_p7_05 p=7 d=4 t=retail u=TEST
# form | Warranty Card
Brightway Electronics — Product Warranty
Product: Coffee maker (Model CM-200)
Purchase date: March 15
Warranty period: 2 years from purchase date
Covered: defects in materials and workmanship
Not covered: damage from misuse, accidents, or unauthorized repairs
To make a claim, call 1-800-555-0102 and have your receipt ready.
? Until when does the warranty last? | reading.inference | inference
* March 15, two years after the purchase
- March 15 of the following year
- The end of the purchase year
- Six months after purchase
= "2 years from purchase date".
? Which situation would most likely be covered? | reading.inference | not_mentioned
* The coffee maker stops working because of a faulty part.
- The coffee maker is dropped on the floor.
- A friend tries to repair the coffee maker.
- The coffee maker is used incorrectly.
= Bảo hành lỗi vật liệu, tay nghề; không bảo hành tai nạn, dùng sai, sửa không ủy quyền.
? What should customers do to make a claim? | reading.detail |
* Telephone the company with proof of purchase
- Return the product to the store
- Send a photo by e-mail
- Fill out an online form
= Gọi 1-800 và chuẩn bị biên lai.

@f9_p7_06 p=7 d=3 t=transportation u=TEST
# article | City News
New Bike Lanes Open Downtown

The city opened five kilometers of new bike lanes in the downtown area on Monday. The lanes are separated from car traffic by low concrete barriers, making them safer for cyclists.

Mayor Linda Chen said the project is part of a plan to reduce traffic and pollution. The city also plans to add 200 new bike parking spaces by the end of the year.
? What is the article mainly about? | reading.main_idea |
* New bicycle lanes
- A traffic accident
- A new mayor
- A parking fee increase
= Làn xe đạp mới.
? What makes the lanes safer? | reading.detail |
* Barriers separating them from cars
- Special lighting
- Lower speed limits
- Police patrols
= Rào bê tông thấp.
? What does the city plan to do by the end of the year? | reading.detail |
* Add more bike parking
- Build a new road
- Hire more police
- Lower bus fares
= Thêm 200 chỗ đỗ xe đạp.

@f9_p7_07 p=7 d=3 t=technology u=TEST
# review | Product Review
QuietPro Headphones ★★★★☆
Reviewed by Sam Lee

I use these headphones every day on my train commute. The noise cancellation is excellent — I can barely hear the train. The sound quality is great, and they're comfortable for long periods. My only complaint is the carrying case, which feels cheap and doesn't close properly. Overall, I'm very happy with my purchase.
? When does Mr. Lee use the headphones? | reading.detail |
* While commuting
- While exercising
- At the office
- While sleeping
= Trên tàu đi làm.
? The word "close" in paragraph 1 is closest in meaning to | reading.vocab_in_context | | d=4 | r=1
* shut
- finish
- approach
- near
= "the carrying case... doesn't close properly" → hộp đựng không đóng kín được → shut.
? What problem does Mr. Lee mention? | reading.problem |
* The case is poorly made.
- The battery dies quickly.
- The sound is unclear.
- They are uncomfortable.
= Hộp đựng kém chất lượng.

@f9_p7_08 p=7 d=5 t=finance u=TEST
# article | Business Brief
Local Credit Union Expands

Harbor Credit Union announced on Tuesday that it will open three new branches in the region next year. — [1] — The expansion comes after the credit union's membership grew by 25 percent over the past two years.

The new branches will be located in Westfield, Lakeview, and Northgate. — [2] — Each branch will offer full banking services, including loans and financial planning.

"We want to make banking more convenient for our members," said CEO Tom Barnes. — [3] — The credit union expects to hire about 45 new employees. — [4] —
? What is the article mainly about? | reading.main_idea |
* A financial organization's growth plans
- The merger of two banks
- The appointment of a new CEO
- A new loan program for members
= Mở ba chi nhánh mới.
? According to the article, why is the credit union expanding? | reading.reason | word_repeat
* More people have joined it.
- Interest rates fell by 25 percent.
- Its competitors closed branches.
- Its CEO plans to retire.
= Thành viên tăng 25%. B lặp con số 25.
? What is indicated about the new branches? | reading.detail |
* They will provide a full range of services.
- They will open on Tuesday.
- They will offer only loans.
- They will replace the main office.
= "full banking services, including loans and financial planning".
? In which of the positions marked [1], [2], [3], and [4] does the following sentence best belong? "Job openings will be posted on its website in the coming months." | reading.sentence_insertion | sentence_insert
* [4]
- [1]
- [2]
- [3]
= Ngay sau câu về tuyển khoảng 45 nhân viên mới.

@f9_p7_09 p=7 d=4 t=office u=TEST
# email | To: All Staff | From: Laura White | Date: October 6 | Subject: Office supplies
Hello everyone,

To reduce costs, we're changing how office supplies are ordered. — [1] — Starting next week, please submit all requests through the online form on the intranet instead of e-mailing me directly. — [2] —

Orders will be placed every Tuesday. — [3] — Requests received after Monday at 5 P.M. will be included in the following week's order. Urgent requests can still be made by phone at extension 220. — [4] —

Thank you for your help,
Laura White
Office Administrator
? What is the purpose of the e-mail? | reading.purpose |
* To explain a new ordering procedure
- To announce a budget increase
- To introduce a new supplier
- To request feedback
= Quy trình đặt văn phòng phẩm mới.
? How should staff submit requests? | reading.detail |
* Through an online form
- By e-mail
- In person
- By fax
= Mẫu trực tuyến.
? When are orders placed? | reading.detail |
* On Tuesdays
- On Mondays
- On Fridays
- Every day
= Mỗi thứ Ba.
? In which of the positions marked [1], [2], [3], and [4] does the following sentence best belong? "This schedule allows us to combine all requests into one delivery and save on shipping." | reading.sentence_insertion | sentence_insert | r=1
* [3]
- [1]
- [2]
- [4]
= "This schedule" chỉ lịch đặt hàng mỗi thứ Ba ở câu ngay trước [3]: "Orders will be placed every Tuesday".

@f9_p7_10 p=7 d=4 t=events u=TEST
# text_message | Online chat discussion
Olivia Hart [10:00 A.M.]: The caterer for Friday's client lunch just called. They can't provide the vegetarian dishes we ordered.
Nathan Brooks [10:02 A.M.]: How many guests are vegetarian?
Olivia Hart [10:03 A.M.]: Five out of twenty.
Grace Kim [10:05 A.M.]: The Italian place on Elm Street has great vegetarian options. I can call them.
Nathan Brooks [10:06 A.M.]: Please do. We can order those dishes separately.
Grace Kim [10:15 A.M.]: Done. They'll deliver at noon on Friday.
? What problem is being discussed? | reading.problem |
* Some food cannot be provided.
- A client canceled.
- The lunch was moved.
- The caterer is closed.
= Không cung cấp được món chay.
? At 10:06 A.M., what does Mr. Brooks mean when he writes, "Please do"? | reading.implied_meaning |
* He wants Ms. Kim to contact a restaurant.
- He wants to cancel the lunch.
- He will call the caterer.
- He agrees to change the menu.
= Đồng ý cho Grace gọi nhà hàng Ý.
? What will happen on Friday at noon? | reading.detail |
* Some dishes will be delivered.
- A client meeting will end.
- The caterer will call.
- The menu will be changed.
= Giao món chay.

// Multiple passages
@f9_p7_11 p=7 d=4 t=retail u=TEST
# advertisement | Advertisement
GreenTech Phones — Trade-In Event
Trade in your old phone and get credit toward a new one!
Phones under 2 years old: $200 credit
Phones 2–4 years old: $100 credit
Phones over 4 years old: $30 credit
Event runs June 1–15 at all GreenTech stores.
# email | To: support@greentech.com | From: Brian Hall | Date: June 16 | Subject: Trade-in question
Hello,

I traded in my phone at your Riverside store on June 10. The phone was three years old and in good condition. However, I only received $30 in credit. I believe I should have received more.

Could you please look into this?

Brian Hall
? What is the purpose of the advertisement? | reading.purpose |
* To promote a trade-in event
- To announce a store opening
- To advertise a repair service
- To sell used phones
= Đổi điện thoại cũ.
? How much credit should Mr. Hall have received? | reading.cross_reference |
* $100
- $200
- $30
- $130
= Máy 3 năm → $100.
? When did Mr. Hall trade in his phone? | reading.detail |
* During the event
- Before the event
- After the event
- On the last day
= 10/6 trong thời gian 1–15/6.
? Why did Mr. Hall write the e-mail? | reading.purpose |
* To report a possible error
- To buy a new phone
- To cancel an order
- To ask about store hours
= Nghi bị tính sai.
? What does Mr. Hall mention about his phone? | reading.detail |
* It was in good condition.
- It was damaged.
- It was new.
- It was lost.
= Tình trạng tốt.

@f9_p7_12 p=7 d=5 t=hr u=TEST
# notice | Job Posting
Sunrise Elementary School — After-School Program Assistant
Hours: Monday–Friday, 3–6 P.M.
Duties: supervising children, helping with homework, and leading games.
Requirements: experience working with children; first aid certificate (or willingness to obtain one within 30 days).
Pay: $18 per hour
Apply by sending a résumé to jobs@sunriseschool.org by August 15.
# email | To: jobs@sunriseschool.org | From: Hannah Scott | Date: August 10 | Subject: After-School Program Assistant
Dear Hiring Committee,

I would like to apply for the after-school program assistant position. I have worked as a summer camp counselor for three years, where I organized activities for children aged 6 to 12.

I do not currently have a first aid certificate, but I have registered for a course that begins next week. My résumé is attached.

Hannah Scott
? What is one duty of the position? | reading.detail | word_repeat
* Assisting students with assignments
- Organizing summer camps
- Teaching a first aid course
- Planning school lunches
= "helping with homework". B, C lặp từ trong e-mail.
? What qualification does Ms. Scott have? | reading.cross_reference | cross_reference
* Experience caring for young people
- A first aid certificate
- A teaching degree
- Experience as a school administrator
= Ba năm làm trại hè cho trẻ 6–12 tuổi.
? What is suggested about the first aid requirement? | reading.cross_reference | cross_reference
* Ms. Scott can satisfy it within the allowed time.
- Ms. Scott will be rejected for not meeting it.
- It applies only to full-time staff.
- It must be met before the interview.
= Có 30 ngày để lấy chứng chỉ; khoá học bắt đầu tuần sau.
? How many hours per week does the job involve? | reading.inference | inference
* 15
- 3
- 18
- 30
= 3 giờ/ngày × 5 ngày. C lặp mức lương $18, D lặp "30 days".
? What is true about Ms. Scott's application? | reading.detail |
* It was sent five days before the deadline.
- It was sent on the deadline.
- It did not include a résumé.
- It was sent by mail.
= 10/8, hạn 15/8.

@f9_p7_13 p=7 d=5 t=travel u=TEST
# email | To: Grand Lake Resort | From: Michael Young | Date: February 2 | Subject: Group reservation
Hello,

I'm planning a company retreat for 15 people from March 20 to 22. We'll need 15 single rooms and a meeting room for both days. Could you also arrange a team dinner on the evening of March 21?

Michael Young
# form | Resort Quote
Grand Lake Resort — Quote for Michael Young
Single room: $120/night (groups of 10+: $100/night)
Meeting room: $300/day
Team dinner: $40/person
Free activities: kayaking, hiking, yoga
# email | To: Michael Young | From: Grand Lake Resort | Date: February 4 | Subject: RE: Group reservation
Dear Mr. Young,

Thank you for your inquiry. We can accommodate your group and provide a meeting room on March 20 and 21. Please note that kayaking will be unavailable in March due to cold water temperatures, but hiking and yoga will be available.

Grand Lake Resort
? How many nights will the group stay? | reading.detail |
* Two
- Three
- One
- Four
= 20–22 tháng 3.
? How much will each room cost per night? | reading.cross_reference |
* $100
- $120
- $300
- $40
= Nhóm 15 người ≥ 10.
? What is the total cost of the team dinner? | reading.cross_reference |
* $600
- $400
- $300
- $1,500
= 15 × $40.
? In the second e-mail, the word "accommodate" in paragraph 1 is closest in meaning to | reading.vocab_in_context | | d=4 | r=1
* have room for
- agree with
- adjust
- lend money to
= "We can accommodate your group" → có đủ chỗ cho cả đoàn → have room for.
? What is the cost of the meeting room for the stay? | reading.cross_reference |
* $600
- $300
- $900
- $1,200
= 2 ngày × $300.

@f9_p7_14 p=7 d=5 t=marketing u=TEST
# email | To: Marketing Team | From: Sophie Turner | Date: April 3 | Subject: Product launch video
Hi team,

We need a short promotional video for the launch of our new running shoes on May 15. The video should be no longer than 60 seconds and ready by May 1. Our budget is $5,000. Please get quotes from a few production companies.

Thanks,
Sophie
# form | Video Production Quotes
Company — Price — Delivery time
Motion Pro — $4,500 — 4 weeks
Bright Films — $3,800 — 6 weeks
Swift Media — $5,500 — 2 weeks
Clear Vision — $4,200 — 3 weeks
# email | To: Sophie Turner | From: Ethan Ross | Date: April 5 | Subject: RE: Product launch video
Hi Sophie,

I've hired the least expensive company that can meet our deadline and stay within budget. They will start filming next week.

Ethan
? What is the video for? | reading.purpose |
* A product launch
- A training program
- A job advertisement
- A customer survey
= Ra mắt giày chạy.
? Which company is over budget? | reading.cross_reference |
* Swift Media
- Motion Pro
- Bright Films
- Clear Vision
= $5,500 > $5,000.
? Why was Bright Films not hired? | reading.cross_reference |
* It could not finish on time.
- It was too expensive.
- It had poor reviews.
- It was not available.
= 6 tuần từ 5/4 > 1/5.
? Which company did Mr. Ross most likely hire? | reading.cross_reference |
* Clear Vision
- Motion Pro
- Bright Films
- Swift Media
= Rẻ nhất trong nhóm kịp hạn (3 tuần) và trong ngân sách.
? In the second e-mail, the word "meet" in paragraph 1 is closest in meaning to | reading.vocab_in_context | | d=4 | r=1
* satisfy
- greet
- gather
- join
= "the least expensive company that can meet our deadline" → đáp ứng thời hạn → satisfy.

@f9_p7_15 p=7 d=5 t=office u=TEST
# notice | Office Notice
Shared Kitchen Rules
• Label all food with your name and date.
• The refrigerator will be cleaned every Friday at 3 P.M. Unlabeled items will be thrown away.
• Please wash your dishes immediately after use.
• The microwave may be used for up to 3 minutes at a time during lunch hours (12–2 P.M.).
# email | To: Office Manager | From: Dan Price | Date: Friday, May 9 | Subject: Missing lunch
Hi,

I left my lunch in the refrigerator this morning, but it was gone when I went to get it at 3:30 P.M. I didn't have time to label it because I was rushing to a meeting. Is there any way to find out what happened?

Dan Price
# email | To: Dan Price | From: Office Manager | Date: Friday, May 9 | Subject: RE: Missing lunch
Hi Dan,

I'm sorry about your lunch. Unfortunately, it was likely removed during this afternoon's cleaning. Please remember to label your food in the future. As a small apology, I've left a voucher for the café downstairs on your desk.

Office Manager
? What is the purpose of the notice? | reading.purpose |
* To explain kitchen rules
- To announce a new kitchen
- To request volunteers
- To advertise a café
= Quy định bếp chung.
? How long can the microwave be used at lunchtime? | reading.detail |
* Up to three minutes
- Up to five minutes
- Up to ten minutes
- There is no limit
= Tối đa 3 phút.
? Why was Mr. Price's lunch most likely thrown away? | reading.cross_reference |
* It did not have a label.
- It was too old.
- It was in the freezer.
- It was spoiled.
= Không dán nhãn, bị dọn lúc 3 giờ thứ Sáu.
? When was the refrigerator cleaned? | reading.cross_reference |
* At 3 P.M. on May 9
- In the morning on May 9
- At noon on May 9
- On Thursday
= Thứ Sáu 3 giờ.
? What did the office manager give Mr. Price? | reading.detail |
* A voucher
- A refund
- A new lunch
- A label maker
= Phiếu quán café.
