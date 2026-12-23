// Placement form D — 52 questions (L 26 + R 26), about a quarter of each Part of the real test. PLACEMENT usage: never shown in practice,
// dictation or other tests. Difficulty is spread 1-5 inside every Part for the Rasch estimate.

// Part 1 — 2 photographs
@pl4_p1_04 p=1 d=2 t=retail u=PLACEMENT img=pl4_p1_04.jpg
img: A man in a red jacket is walking down an aisle in a large supermarket. Tall shelves full of products line both sides, and a display stand is in the middle of the floor.
? _ | listening.photo_action | wrong_action
* A man is walking in a store.
- A man is pushing a shopping cart.
- A cashier is scanning some items.
- Some boxes are being unpacked.
= Người đàn ông đang đi trong cửa hàng; không có xe đẩy hay thu ngân.
~ aisle, display stand

@pl4_p1_05 p=1 d=4 t=transportation u=PLACEMENT img=pl4_p1_05.jpg
img: A truck with a red cab and a large white cargo box is on a street next to the curb. Bare trees and an old building are behind it.
? _ | listening.photo_state | related_object
* A truck is next to a sidewalk.
- Some goods are being unloaded from a truck.
- A driver is washing a truck.
- Cars are parked in a row along the road.
= Xe tải ở sát lề đường. Không ai bốc hàng hay rửa xe, chỉ có một chiếc xe.
~ cab, cargo, curb

// Part 2 — 6 question-response
@pl4_p2_01 p=2 d=1 t=office u=PLACEMENT
> M UK: Where do we keep the spare keys?
? _ | listening.wh_question | wrong_wh
* In the top drawer of the front desk.
- Three of them.
- Yesterday afternoon.
= Hỏi Where.

@pl4_p2_02 p=2 d=2 t=travel u=PLACEMENT
> W AU: How long does it take to get to the airport by taxi?
? _ | listening.wh_question | wrong_wh
* About thirty minutes.
- About forty dollars.
- From terminal two.
= Hỏi How long.

@pl4_p2_04 p=2 d=3 t=retail u=PLACEMENT
> W US: Could you help me find a jacket in a larger size?
? _ | listening.request |
* Sure, let me check our stock.
- It's a nice color.
- I found it yesterday.
= Đồng ý giúp.

@pl4_p2_05 p=2 d=3 t=hr u=PLACEMENT
> M AU: You've signed up for the safety course, haven't you?
? _ | listening.tag_question |
* Yes, I'm taking it next week.
- It's very safe here.
- The course is long.
= Xác nhận.

@pl4_p2_06 p=2 d=4 t=office u=PLACEMENT
> W UK: Why hasn't the new printer been installed yet?
? _ | listening.wh_question | indirect
* The technician is coming on Monday.
- On the third floor.
- It prints very quickly.
= Lý do gián tiếp.

@pl4_p2_07 p=2 d=5 t=marketing u=PLACEMENT
> M CA: Should we launch the ad campaign this month or next?
? _ | listening.choice | indirect
* That depends on the budget meeting.
- Yes, it's a good campaign.
- I saw the ad last month.
= Trả lời gián tiếp: còn tùy.

// Part 3 — 3 conversations
@pl4_p3_01 p=3 d=2 t=travel u=PLACEMENT
> W CA: Hello, I'd like to change my hotel reservation. I'm booked for Friday and Saturday, but I need to arrive on Thursday.
> M UK: Let me check... Yes, we have a room available on Thursday. Would you like to keep the same room type?
> W CA: Yes, please.
> M UK: All right. The Thursday rate is a little lower, so your total will go down slightly.
? Why is the woman calling? | listening.purpose | d=1
* To change a reservation
- To cancel a booking
- To complain about a room
- To ask about breakfast
= Đổi đặt phòng.
? When will the woman arrive? | listening.detail |
* On Thursday
- On Friday
- On Saturday
- On Sunday
= Đến thứ Năm.
? What does the man say about the price? | listening.detail | d=3
* The total will be lower.
- It will increase.
- It includes breakfast.
- It requires a deposit.
= Giá thứ Năm thấp hơn.

@pl4_p3_02 p=3 d=3 t=office u=PLACEMENT
> M US: Sarah, the client wants the final design by Wednesday instead of Friday.
> W AU: That's two days earlier. We still have to finish the color changes.
> M US: I know. Could we ask Daniel to help? He finished his project yesterday.
> W AU: Good idea. I'll ask him this morning.
? What problem are the speakers discussing? | listening.problem | d=2
* A deadline has been moved up.
- A client canceled an order.
- A design was rejected.
- A coworker is sick.
= Hạn chót sớm hơn.
? What does the man suggest? | listening.suggestion |
* Asking a coworker for help
- Asking the client for more time
- Working on the weekend
- Changing the design
= Nhờ Daniel giúp.
? What does the man say about Daniel? | listening.detail | d=4
* He has completed his project.
- He is on vacation.
- He is the client's contact.
- He designed the logo.
= Vừa xong dự án.

@pl4_p3_03 p=3 d=4 t=retail u=PLACEMENT
g: Delivery Options
g| Option | Time | Cost
g| Standard | 5–7 days | Free
g| Express | 2–3 days | $12
g| Next Day | 1 day | $25
g| Same Day | Today | $40
> W UK: Hi, I'd like to order this desk chair, but I need it by Friday. Today is Tuesday.
> M CA: Then standard delivery won't work. You'd need one of the faster options.
> W UK: What's the cheapest one that would get it to me in time?
> M CA: The one that takes two to three days. It should arrive Thursday or Friday.
? What does the woman want to buy? | listening.detail | d=2
* A chair
- A desk
- A lamp
- A bookshelf
= Ghế văn phòng.
? Look at the graphic. How much will the woman most likely pay for delivery? | listening.graphic | d=5
* $12
- Free
- $25
- $40
= Express 2–3 ngày.
? Why can't the woman choose standard delivery? | listening.reason | d=4
* It would arrive too late.
- It is not available in her area.
- It costs too much.
- It requires a signature.
= 5–7 ngày quá muộn.

// Part 4 — 3 talks (the last one with a graphic)
@pl4_p4_01 p=4 d=3 t=retail u=PLACEMENT
> M AU: Attention, shoppers. Our bakery department has just taken fresh bread out of the oven. All loaves are buy one, get one free for the next hour. Also, please remember that the store will close early today, at six P.M., because of the holiday. We'll be open at our regular time tomorrow.
? Where is the announcement being made? | listening.location | d=2
* At a grocery store
- At a restaurant
- At a factory
- At a bank
= Siêu thị có quầy bánh.
? What is being offered for the next hour? | listening.detail |
* A free loaf with a purchase
- A discount on cakes
- Free coffee
- Free delivery
= Mua một tặng một.
? Why will the store close early? | listening.reason | d=4
* Because of a holiday
- For cleaning
- For an inventory check
- Because of a staff meeting
= Ngày lễ.

@pl4_p4_02 p=4 d=4 t=office u=PLACEMENT
> W CA: Hi, Peter. This is Lisa from the IT department. I'm calling about the laptop you reported as slow. I checked it this morning, and the hard drive is almost full. I've moved your older files to the shared server so it should run faster now. You can pick it up from my desk any time after two. Let me know if you have any problems.
? Why is the speaker calling? | listening.purpose | d=3
* To report on a repair
- To request a new laptop
- To schedule a training
- To ask about a file
= Báo kết quả sửa máy.
? What was the problem with the laptop? | listening.problem | d=4
* Its storage was nearly full.
- Its screen was broken.
- It had a virus.
- Its battery was dead.
= Ổ cứng gần đầy.
? What can Peter do after two? | listening.detail | d=5
* Collect his laptop
- Attend a meeting
- Call the help desk
- Download new software
= Lấy laptop.

@pl4_p4_03 p=4 d=5 t=travel u=PLACEMENT
g: Tour Prices
g| Tour | Length | Price per person
g| Old Town Walk | 2 hours | $15
g| Harbor Cruise | 3 hours | $40
g| Mountain Trip | 6 hours | $65
g| Night Market | 3 hours | $25
> M UK: Hello, this is Tom at the Seaview Hotel front desk, returning your call about tours for Saturday. You mentioned that you'd prefer something on the water, and that you need to be back by early afternoon for a meeting. The tour you're interested in starts at nine and fits that perfectly. I can book it for you and add it to your room bill. Just let me know how many tickets you'd like.
? Who most likely is the speaker? | listening.speaker_identity | d=3
* A hotel employee
- A tour guide
- A boat captain
- A travel agent
= Nhân viên lễ tân khách sạn.
? Look at the graphic. How much will one ticket cost? | listening.graphic | d=5
* $40
- $15
- $65
- $25
= Tour trên nước → Harbor Cruise $40.
? What does the speaker offer to do? | listening.offer | d=4
* Charge the tickets to a room
- Arrange a taxi
- Change a meeting time
- Send a brochure
= Tính vào hóa đơn phòng.
~ room bill, book

// Part 5 — 8 incomplete sentences
@pl4_p5_01 p=5 d=1 t=office u=PLACEMENT
? The meeting will start ___ ten o'clock. | grammar.preposition |
* at
- on
- in
- for
= "at + giờ".

@pl4_p5_03 p=5 d=2 t=retail u=PLACEMENT
? The new folding bicycle is ___ than the model our shop carried before. | grammar.comparison |
* lighter
- lightest
- light
- lightly
= So sánh hơn.

@pl4_p5_05 p=5 d=3 t=events u=PLACEMENT
? The conference room can ___ up to eighty people. | vocab.verb |
* hold
- carry
- fill
- bring
= "hold" = chứa.

@pl4_p5_07 p=5 d=3 t=marketing u=PLACEMENT
? The new advertisement was ___ received by the public. | vocab.adverb |
* warmly
- warm
- warmth
- warmer
= Trạng từ bổ nghĩa "received".

@pl4_p5_08 p=5 d=4 t=technology u=PLACEMENT
? The IT team recommends ___ your password every three months. | grammar.gerund |
* changing
- change
- to change
- changed
= "recommend + V-ing".

@pl4_p5_10 p=5 d=4 t=manufacturing u=PLACEMENT
? The factory is running at full ___ to meet the holiday demand. | vocab.noun |
* capacity
- capable
- capably
- capabilities
= "at full capacity".

@pl4_p5_11 p=5 d=5 t=office u=PLACEMENT
? It is essential that every employee ___ the new security rules. | grammar.subjunctive |
* follow
- follows
- followed
- following
= Giả định.

@pl4_p5_12 p=5 d=5 t=finance u=PLACEMENT
? Not until the audit was completed ___ the problem with the accounts. | grammar.inversion |
* did the manager notice
- the manager noticed
- noticed the manager
- the manager did notice
= Đảo ngữ sau "Not until".

// Part 6 — 1 text (4 blanks, one sentence insertion)
@pl4_p6_01 p=6 d=3 t=retail u=PLACEMENT
# notice | Customer Notice | Greenway Pharmacy
Dear Customers,

Beginning July 1, Greenway Pharmacy will [[1]] its weekend hours. We will now be open from 9 A.M. to 7 P.M. on Saturdays and Sundays.

[[2]] This change was made in response to many requests from our customers.

In addition, prescriptions can now be [[3]] online and picked up within two hours. Simply visit our website and [[4]] the instructions.

Thank you for choosing Greenway Pharmacy.
? _ | vocab.verb | d=2
* extend
- extent
- extensive
- extension
= Kéo dài giờ.
? _ | reading.sentence_insertion | d=4
* Previously, we closed at 3 P.M. on weekends.
- We will be closed on weekends.
- Our pharmacy is moving to a new address.
- Prescriptions are no longer available.
= Bối cảnh trước khi thay đổi.
? _ | grammar.verb_tense | d=3
* ordered
- ordering
- order
- orders
= Bị động "be + V3".
? _ | grammar.verb_form | d=4
* follow
- following
- followed
- to follow
= Song song "visit … and follow".

// Part 7 — 3 single passages (2/3/4 questions) + 1 multiple-passage set (5 questions)
@pl4_p7_01 p=7 d=2 t=office u=PLACEMENT
# text_message | Text message chain
Ella Park [3:05 P.M.]: Hi Ryan, are you still at the office supply store?
Ryan Shaw [3:06 P.M.]: Yes, I'm in line to pay.
Ella Park [3:07 P.M.]: Could you also get a pack of printer ink? We just ran out.
Ryan Shaw [3:08 P.M.]: No problem.
? Where is Mr. Shaw? | reading.detail | d=1
* At a store
- At the office
- At home
- At a bank
= Cửa hàng văn phòng phẩm.
? At 3:08 P.M., what does Mr. Shaw mean when he writes, "No problem"? | reading.implied_meaning | d=3
* He will buy the ink.
- He has finished shopping.
- He knows where the printer is.
- He has enough money.
= Đồng ý mua mực.

@pl4_p7_02 p=7 d=3 t=travel u=PLACEMENT
# advertisement | Advertisement
Coastline Bus Tours

Explore the beautiful coast on our full-day bus tour! Visit three fishing villages, enjoy a seafood lunch, and stop at Bluewater Beach.
Tours depart daily at 8 A.M. from the City Center Station.
Adults: $65 | Children (under 12): $35
Book online and save 10%.
? What is included in the tour? | reading.detail | d=2
* A meal
- Hotel pickup
- A boat ride
- Souvenirs
= Bữa trưa hải sản.
? Where do tours depart from? | reading.detail |
* A bus station
- A beach
- A fishing village
- A hotel
= City Center Station.
? How can customers get a discount? | reading.detail | d=4
* By booking online
- By traveling in a group
- By paying in cash
- By booking early
= Đặt trực tuyến giảm 10%.

@pl4_p7_03 p=7 d=4 t=hr u=PLACEMENT
# email | To: All Employees | From: Grace Kim | Date: August 3 | Subject: Wellness program
Dear colleagues,

I'm pleased to announce that our company will launch a wellness program in September. — [1] — The program will include weekly yoga classes, healthy cooking workshops, and monthly health checks.

All activities will take place in the community room on the first floor. — [2] — Participation is free for all employees.

To join, please sign up on the HR portal by August 25. — [3] — Spaces in the yoga classes are limited to twenty people per session. — [4] —

Grace Kim
HR Manager
? What is the purpose of the e-mail? | reading.purpose | d=3
* To introduce a new program
- To announce a new HR manager
- To request feedback
- To explain a health insurance plan
= Chương trình chăm sóc sức khỏe.
? What is NOT mentioned as part of the program? | reading.not_true |
* Swimming lessons
- Yoga classes
- Cooking workshops
- Health checks
= Không có bơi.
? What is indicated about the yoga classes? | reading.inference |
* They have limited space.
- They cost extra.
- They are held outdoors.
- They are only for managers.
= Giới hạn 20 người.
? In which of the positions marked [1], [2], [3], and [4] does the following sentence best belong? "Employees are encouraged to register early." | reading.sentence_insertion | d=5
* [4]
- [1]
- [2]
- [3]
= Sau câu chỗ có hạn.

@pl4_p7_04 p=7 d=5 t=events u=PLACEMENT
# web_page | Web page
Northfield Business Conference — October 14–15
Registration: Early (by September 15) $180 • Regular $240 • Student $90
Day 1: talks on marketing and sales. Day 2: workshops on finance and leadership.
Conference hotel: The Lakeview Hotel offers attendees a 15% discount on rooms booked before October 1.
# email | To: info@northfieldconf.org | From: Priya Nair | Date: September 10 | Subject: Registration
Hello,

I have just registered for the conference. I am mainly interested in the finance workshops, so I may attend only the second day. Is there a one-day price?

I have also booked two nights at the Lakeview Hotel.

Priya Nair
# email | To: Priya Nair | From: Northfield Conference Team | Date: September 11 | Subject: RE: Registration
Dear Ms. Nair,

Thank you for registering. We do not offer one-day tickets, but your registration includes recordings of every talk, so you can watch the Day 1 sessions later.

Please remember to show your conference badge at the hotel to receive your discount.

Northfield Conference Team
? How much did Ms. Nair most likely pay to register? | reading.cross_reference | d=4
* $180
- $240
- $90
- $120
= Đăng ký 10/9, trước 15/9 → giá sớm $180.
? Which day is Ms. Nair most interested in? | reading.cross_reference | d=4
* October 15
- October 14
- September 15
- October 1
= Hội thảo tài chính ở ngày 2 → 15/10.
? What is suggested about Ms. Nair's hotel booking? | reading.cross_reference | d=5
* It qualifies for a discount.
- It was made after October 1.
- It includes breakfast.
- It must be canceled.
= Đặt trước 1/10 → được giảm 15%.
? What does the conference team tell Ms. Nair? | reading.detail | d=3
* She can watch recordings of the talks.
- She can buy a one-day ticket.
- She must register again.
- She will receive a refund.
= Có bản ghi các buổi nói.
? In the second e-mail, the word "show" in paragraph 2 is closest in meaning to | reading.vocab_in_context | | d=4
* present
- explain
- prove
- guide
= "show your badge" → xuất trình.
~ attendee, badge
