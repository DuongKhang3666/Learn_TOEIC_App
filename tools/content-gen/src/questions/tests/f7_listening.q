// Full test 7 — Listening (Parts 1-4). TEST usage: never shown in practice.
// Part 1 — 6 photographs
@f7_p1_01 p=1 d=1 t=office u=TEST img=f7_p1_01.jpg
img: A laptop, a desk lamp, and some stacks of books and papers are on a wooden desk in a bright room. No one is at the desk.
? _ | listening.photo_state | person_absent
* A laptop has been placed on a desk.
- A woman is turning on a lamp.
- Some books are being put on a shelf.
- A desk is being assembled.
= Không có người → loại câu hành động. Laptop đặt trên bàn (trạng thái).
~ desk lamp, stack

@f7_p1_02 p=1 d=1 t=outdoors u=TEST img=f7_p1_02.jpg
img: Rows of straw umbrellas stand on a sandy beach near the water. Some lounge chairs are stacked together. There are no people.
? _ | listening.photo_state | person_absent
* Some umbrellas have been set up on a beach.
- Some people are lying in the sun.
- Some chairs are being unfolded.
- A boat is being pulled onto the sand.
= Không có người. Dù đã được dựng thành hàng; ghế đang chồng lên nhau, không ai mở ra.
~ umbrella, lounge chair

@f7_p1_03 p=1 d=2 t=retail u=TEST img=f7_p1_03.jpg
img: Green plastic crates fill the shelves of a supermarket's produce section. Some crates hold vegetables, but many are empty. No one is in the picture.
? _ | listening.photo_state | person_absent
* Some crates are on the shelves.
- A clerk is stacking some vegetables.
- A shopper is pushing a cart.
- Some shelves are being cleaned.
= Không có người → loại câu có nhân viên/khách. Thùng nhựa nằm trên kệ.
~ produce section, crate

@f7_p1_04 p=1 d=2 t=dining u=TEST img=f7_p1_04.jpg
img: Pastries are displayed in a glass case on a café counter. Paper cups and bags are lined up on the counter behind it. No staff are visible.
? _ | listening.photo_state | person_absent
* Some baked goods are in a display case.
- A woman is pouring some coffee.
- Some pastries are being wrapped.
- A customer is paying at a counter.
= Không có người → loại câu hành động. Bánh ngọt được bày trong tủ kính.
~ pastry, display case

@f7_p1_05 p=1 d=3 t=transportation u=TEST img=f7_p1_05.jpg
img: An airplane is parked on the ground at an airport. Several luggage carts are lined up on the pavement nearby, and a few service vehicles are next to them.
? _ | listening.photo_state | related_object
* Some carts have been lined up near an aircraft.
- Passengers are walking up some stairs.
- An airplane is taking off.
- Some luggage is being loaded onto a truck.
= Xe chở hành lý xếp hàng gần máy bay (trạng thái). Máy bay đang đậu, không cất cánh; không thấy hành khách.
~ aircraft, luggage cart

@f7_p1_06 p=1 d=3 t=office u=TEST img=f7_p1_06.jpg
img: A whiteboard is mounted on a wall. Diagrams with circles and arrows have been drawn on it in green marker. No one is in the room.
? _ | listening.photo_state | person_absent
* Some diagrams have been drawn on a board.
- A man is erasing a whiteboard.
- A board is being hung on a wall.
- Some people are taking notes.
= Không có người. Sơ đồ đã được vẽ sẵn trên bảng (trạng thái "have been drawn").
~ diagram, marker

// Part 2 — 25 question-response items
@f7_p2_01 p=2 d=1 t=office u=TEST
> W UK: Where's the spare key to the supply closet?
? _ | listening.wh_question | wrong_wh
* Ask the receptionist.
- About twenty boxes.
- It closes at six.
= Trả lời gián tiếp nơi có chìa khóa.

@f7_p2_02 p=2 d=1 t=hr u=TEST
> M CA: Who's leading the orientation for the summer interns?
? _ | listening.wh_question | wrong_wh
* Ms. Carter from HR.
- Next Monday at nine.
- About six students.
= Hỏi Who → người.

@f7_p2_03 p=2 d=1 t=travel u=TEST
> W AU: When does the last ferry leave for the island?
? _ | listening.wh_question | wrong_wh
* At nine fifteen tonight.
- From pier three.
- It's twelve dollars.
= Hỏi When → giờ.

@f7_p2_04 p=2 d=1 t=dining u=TEST
> M UK: Is the salmon dish very spicy?
? _ | listening.yes_no |
* No, it's quite mild.
- Yes, I'd like salmon.
- It's on the second page.
= Trả lời Yes/No + giải thích.

@f7_p2_05 p=2 d=2 t=finance u=TEST
> W CA: Why is the accounting office so busy this week?
? _ | listening.wh_question | wrong_wh
* It's the end of the fiscal year.
- On the fourth floor.
- About ten accountants.
= Hỏi Why → lý do.

@f7_p2_06 p=2 d=2 t=office u=TEST
> M AU: How long will the network be down tonight?
? _ | listening.wh_question | wrong_wh
* Only about an hour.
- After the staff leave.
- It's a fast network.
= Hỏi How long → khoảng thời gian.

@f7_p2_07 p=2 d=2 t=retail u=TEST
> W US: Would you like a paper or plastic bag for your groceries?
? _ | listening.choice |
* Paper, please.
- Yes, I would.
- At the checkout.
= Chọn một.

@f7_p2_08 p=2 d=2 t=events u=TEST
> M CA: The band for the reception just canceled.
? _ | listening.statement |
* Let's call the agency for another one.
- The reception desk is busy.
- They played very well.
= Phản hồi bằng giải pháp.

@f7_p2_09 p=2 d=2 t=marketing u=TEST
> W UK: What did you think of the new billboard design?
? _ | listening.wh_question | wrong_wh
* The colors are too dark.
- On Highway 5.
- It cost a lot.
= Hỏi ý kiến → nhận xét.

@f7_p2_10 p=2 d=2 t=technology u=TEST
> M UK: Can you help me set up the projector in Room 4?
? _ | listening.request |
* I'll be there in five minutes.
- It was projected last year.
- Room 4 is on the left.
= Đồng ý giúp.

@f7_p2_11 p=2 d=2 t=hr u=TEST
> W AU: Which candidate did the panel select?
? _ | listening.wh_question | wrong_wh
* The one from Chicago.
- After a long discussion.
- In the board room.
= Hỏi Which → người được chọn.

@f7_p2_12 p=2 d=3 t=office u=TEST
> M CA: Didn't Rebecca order more printer cartridges last week?
? _ | listening.negative_question |
* They haven't arrived yet.
- Black and white, please.
- Last week was busy.
= Trả lời gián tiếp.

@f7_p2_13 p=2 d=3 t=transportation u=TEST
> W US: How often does the airport shuttle run?
? _ | listening.wh_question | wrong_wh
* Every twenty minutes.
- From terminal B.
- It's free for guests.
= Hỏi How often → tần suất.

@f7_p2_14 p=2 d=3 t=office u=TEST
> M AU: Why don't we move the team meeting to the morning?
? _ | listening.suggestion |
* Mornings are better for me too.
- Because the team is small.
- The meeting was useful.
= Đồng ý đề nghị.

@f7_p2_15 p=2 d=3 t=finance u=TEST
> W CA: Who approved this travel expense?
? _ | listening.wh_question | wrong_wh
* The department head did.
- About three hundred dollars.
- A trip to Seattle.
= Hỏi Who → người duyệt.

@f7_p2_16 p=2 d=3 t=retail u=TEST
> M UK: These shoes come in other colors, don't they?
? _ | listening.tag_question |
* Only brown and black.
- They're very comfortable.
- Size nine, please.
= Trả lời về màu sắc.

@f7_p2_17 p=2 d=3 t=travel u=TEST
> W UK: Do you want a window seat or an aisle seat on the flight?
? _ | listening.choice |
* Whichever is available.
- It's a long flight.
- Yes, I'd like that.
= Chọn cái nào cũng được.

@f7_p2_18 p=2 d=3 t=manufacturing u=TEST
> M CA: What's the delivery date for the steel order?
? _ | listening.wh_question | wrong_wh
* It should arrive on the twelfth.
- It's high-quality steel.
- To the main factory.
= Hỏi ngày giao.

@f7_p2_19 p=2 d=3 t=office u=TEST
> W AU: Would you mind proofreading my sales proposal?
? _ | listening.request |
* I'd be happy to.
- The sale ends today.
- It was proven wrong.
= Đồng ý giúp.

@f7_p2_20 p=2 d=4 t=hr u=TEST
> M UK: Why hasn't the job posting gone online yet?
? _ | listening.wh_question | indirect
* The salary hasn't been finalized.
- On our company website.
- About twenty applicants.
= Lý do gián tiếp.

@f7_p2_21 p=2 d=4 t=events u=TEST
> W US: The convention center is fully booked in March.
? _ | listening.statement |
* What about April?
- It's a large center.
- I booked a flight.
= Phản hồi bằng câu hỏi thay thế.

@f7_p2_22 p=2 d=4 t=office u=TEST
> M AU: Hasn't the new software been installed on every computer?
? _ | listening.negative_question | indirect
* IT will finish the second floor tomorrow.
- It's very useful software.
- Every Monday morning.
= Gián tiếp: chưa xong.

@f7_p2_23 p=2 d=4 t=marketing u=TEST
> W CA: When are the survey results due?
? _ | listening.wh_question | indirect
* The deadline was extended.
- Over five hundred people.
- They were positive.
= Gián tiếp: hạn đã được gia hạn.

@f7_p2_24 p=2 d=4 t=retail u=TEST
> M CA: Are you open on public holidays?
? _ | listening.yes_no | indirect
* Our hours are posted on the door.
- It's a public park.
- Yes, I opened it.
= Gián tiếp: xem giờ trên cửa.

@f7_p2_25 p=2 d=4 t=office u=TEST
> W UK: Let's hire a caterer for the client lunch.
? _ | listening.suggestion |
* Is there enough in the budget?
- I had lunch already.
- The client is from Tokyo.
= Hỏi lại ngân sách.

// Part 3 — 13 conversations
@f7_p3_01 p=3 d=3 t=office u=TEST
> M UK: Sophie, did you get the agenda for tomorrow's board meeting?
> W CA: Not yet. Was it sent by e-mail?
> M UK: Yes, this morning. Maybe it went into your spam folder.
> W CA: Let me check. Oh, there it is. Thanks. I'll print copies for everyone.
? What problem does the woman have? | listening.problem | word_repeat
* She cannot find a document that was sent to her.
- Her e-mail account is full.
- She missed a board meeting this morning.
- Her printer is not working.
= Chưa thấy chương trình họp gửi qua e-mail. C lặp "board meeting", "this morning".
? Why does the man mention a spam folder? | listening.reason |
* To suggest where a message might be
- To complain about junk e-mail
- To explain why he sent the agenda late
- To recommend a new e-mail program
= "Maybe it went into your spam folder."
? What will the woman most likely do next? | listening.next_action | wrong_speaker
* Make copies of the agenda
- Send the agenda to the man
- Call the board members
- Write tomorrow's agenda
= "I'll print copies for everyone." B: người gửi là anh ấy.

@f7_p3_02r p=3 d=2 t=retail u=TEST
> W1 US: Hi, we'd like to return this coffee machine. We bought it here last week as a gift for our manager.
> M CA: I'm sorry to hear that. Was there something wrong with it?
> W2 UK: No, it works fine. It's just that she already has the same model at home.
> M CA: I see. Do you have the receipt?
> W1 US: Yes, here it is.
> M CA: Great. I can give you a refund, or you can choose something else from the store.
? Why are the women returning an item? | listening.reason |
* The person it was for already owns one.
- It does not work properly.
- It was the wrong color.
- It was more expensive than expected.
= "she already has the same model at home".
? What does the man ask for? | listening.request |
* A receipt
- An identification card
- The original box
- A credit card
= "Do you have the receipt?"
? What does the man offer the women? | listening.offer |
* A choice between a refund and another item
- A discount on their next purchase
- Free delivery to their office
- A longer warranty
= "I can give you a refund, or you can choose something else".
~ return, refund, receipt

@f7_p3_03 p=3 d=2 t=travel u=TEST
> M CA: Excuse me, I'm supposed to meet a tour group here at nine for the city bus tour.
> W UK: Oh, I'm sorry. The tour left from the north entrance today because of construction here.
> M CA: Really? Is it too late to catch it?
> W UK: It leaves in five minutes. If you hurry, you'll make it. Go straight through the lobby.
? Why is the man at the location? | listening.purpose |
* To join a tour
- To buy a ticket
- To meet a client
- To catch a train
= Gặp đoàn tham quan.
? Why was the meeting place changed? | listening.reason |
* There is construction.
- The weather is bad.
- The bus is too large.
- The guide is late.
= Thi công.
? What does the woman tell the man to do? | listening.request |
* Go through the lobby quickly
- Wait for the next tour
- Call the tour company
- Buy a new ticket
= Đi nhanh qua sảnh.

@f7_p3_04 p=3 d=4 t=hr u=TEST
> W AU: Hi, Ryan. I'm reviewing the schedule for next month, and I see you've requested a week off in the middle of our busiest period.
> M US: Yes, my sister's wedding is in Spain. I booked the flights months ago.
> W AU: I understand. Could you finish the inventory report before you leave?
> M US: Of course. I'll have it done by the Friday before.
? What concern does the woman raise? | listening.problem |
* The man's absence would be at a demanding time.
- The man has not finished a report.
- The man booked the wrong flights.
- The man has used all of his vacation days.
= Xin nghỉ đúng giai đoạn bận nhất.
? Why does the man say, "I booked the flights months ago"? | listening.implied_meaning | implied_meaning
* To indicate that his plans are hard to change
- To complain about the price of tickets
- To ask for help booking a hotel
- To explain why he forgot to tell her
= Ý: kế hoạch đã cố định, khó dời.
? What does the man agree to do? | listening.next_action | time_shift
* Finish a task before his trip
- Return from Spain early
- Work on the Friday after the wedding
- Change the date of his vacation
= Hoàn thành báo cáo tồn kho trước thứ Sáu trước khi đi.

@f7_p3_05 p=3 d=3 t=dining u=TEST
> M UK: Hi, I'm calling from Morgan & Lee Law Firm. We'd like to order lunch for a meeting tomorrow.
> W CA: Certainly. How many people?
> M UK: Twelve. Could you include some gluten-free options?
> W CA: Yes, we have several. I'll send you our menu now, and you can let me know your choices by five o'clock today.
? Why is the man calling? | listening.purpose |
* To order food
- To book a table
- To cancel a meeting
- To ask about a job
= Đặt đồ ăn trưa.
? What does the man ask about? | listening.request |
* Special diet options
- Delivery fees
- Payment methods
- Restaurant hours
= Món không gluten.
? By when must the man make his choices? | listening.detail |
* By five o'clock today
- By tomorrow morning
- By noon
- By the end of the week
= Trước 5 giờ hôm nay.

@f7_p3_06 p=3 d=3 t=technology u=TEST
> W US: Kevin, customers are saying our mobile app crashes when they try to make a payment.
> M CA: Yes, I've seen the reports. It seems to happen only on older phones.
> W US: Can we fix it quickly? We're losing sales.
> M CA: The developers are working on an update. It should be ready by Thursday.
? What problem is being discussed? | listening.problem |
* An app is not working properly.
- A payment was rejected.
- A phone was lost.
- A website is slow.
= Ứng dụng bị lỗi khi thanh toán.
? According to the man, when does the problem occur? | listening.detail |
* On older devices
- At night
- With certain credit cards
- In other countries
= Trên điện thoại đời cũ.
? What will happen by Thursday? | listening.detail |
* An update will be ready.
- A new phone will be released.
- Customers will be refunded.
- The app will be removed.
= Bản cập nhật sẵn sàng.

@f7_p3_07 p=3 d=4 t=construction u=TEST
> M AU: Ms. Kim, this is Harold from Summit Roofing. We were planning to replace your roof on Wednesday, but heavy rain is expected.
> W UK: I see. When can you do it instead?
> M AU: The forecast is clear for Friday and Saturday. Would either day work?
> W UK: Saturday is better. I'll be home all day.
? Why is the man calling? | listening.purpose |
* To change the date of a home repair
- To report storm damage to a roof
- To ask for payment in advance
- To recommend a different roofing material
= Đổi lịch thay mái vì trời mưa.
? What does the man say about Friday and Saturday? | listening.detail | word_repeat
* The weather should be good.
- His crew is fully booked.
- Heavy rain is expected.
- Ms. Kim will be away.
= "The forecast is clear for Friday and Saturday." C là thứ Tư.
? Why does the woman prefer Saturday? | listening.reason |
* She will be at home.
- It costs less on weekends.
- Friday is a holiday.
- The rain will stop on Saturday.
= "I'll be home all day."

@f7_p3_08r p=3 d=4 t=office u=TEST
> M1 UK: So, the plan is to move the accounting team to the fifth floor next weekend. Is everything ready?
> W AU: Almost. The movers are booked for Saturday morning, and the new desks arrived yesterday.
> M2 US: What about the phones and computers? The technicians said they need a full day to connect everything.
> W AU: They're coming on Sunday.
> M1 UK: Well, the end of the quarter is the following Tuesday.
> M2 US: Right. If anything goes wrong, the team won't have time to finish the quarterly reports.
> W AU: I'll ask the technicians whether they can start on Saturday afternoon instead.
? What is being planned? | listening.main_idea |
* An office move
- A new hiring process
- A computer upgrade
- A company retreat
= "move the accounting team to the fifth floor next weekend".
? What does the man imply when he says, "the end of the quarter is the following Tuesday"? | listening.implied_meaning | d=5
* The schedule leaves little time to fix problems.
- The move should be postponed until Tuesday.
- The reports have already been completed.
- The technicians are too expensive.
= Hạn chót quý ngay sau đó → nếu kỹ thuật viên làm Chủ nhật mà gặp sự cố sẽ không kịp xử lý.
? What will the woman ask the technicians? | listening.request |
* Whether they can begin earlier
- Whether they can bring new computers
- How much their work will cost
- Where the new desks should go
= "whether they can start on Saturday afternoon instead".
~ mover, quarterly report, technician

@f7_p3_09 p=3 d=4 t=finance u=TEST
> M US: Hi, Laura. I've reviewed our travel expenses for last quarter. They were twenty percent over budget.
> W AU: That's mainly because of the trade show in Las Vegas. Hotel prices were very high that week.
> M US: Next year, let's book hotels earlier to get better rates.
> W AU: Good idea. I'll set a reminder to book six months in advance.
? What problem does the man mention? | listening.problem |
* Costs were too high.
- A trip was canceled.
- A hotel was closed.
- A trade show was poorly attended.
= Vượt ngân sách 20%.
? What caused the problem? | listening.reason |
* Expensive hotel rooms
- Flight delays
- Extra staff
- Currency changes
= Giá khách sạn cao.
? What will the woman do? | listening.next_action |
* Set a reminder
- Call the hotel
- Cancel a booking
- Revise a budget
= Đặt nhắc nhở.

@f7_p3_10 p=3 d=4 t=events u=TEST
> W UK: Hi, Mark. Hi, Jenna. Thanks for helping with the charity auction next month. We've got about forty items donated so far.
> M CA: That's great. Should we display them online before the event?
> W US: I think so. People could see the items and plan their bids in advance.
> W UK: Good idea. Jenna, can you take photos of the items this week?
> W US: Sure. I'll start tomorrow.
? What are the speakers mainly discussing? | listening.main_idea | word_repeat
* Preparations for a fund-raising event
- How to take better photographs
- Donating items to a museum
- Building a Web site for a store
= Đấu giá từ thiện tháng sau.
? According to the second woman, what is an advantage of the man's idea? | listening.reason | wrong_speaker
* People could decide what to bid on ahead of time.
- More items would be donated.
- The auction could be held online only.
- Fewer volunteers would be needed.
= "People could see the items and plan their bids in advance."
? What will Jenna begin doing tomorrow? | listening.next_action | time_shift
* Taking pictures of donated items
- Posting items online
- Collecting more donations
- Holding the auction
= "can you take photos of the items this week?" — "I'll start tomorrow."

@f7_p3_11 p=3 d=4 t=transportation u=TEST
g: Train Departures — Platform Information
g| Destination | Platform
g| Oxford | 2
g| Cambridge | 5
g| Bristol | 7
g| Brighton | 9
> M AU: Excuse me, which platform does the train to Cambridge leave from?
> W CA: Normally it's on the board, but there's been a change. That platform is closed for repairs, so the Cambridge train is leaving from the Bristol platform today.
> M AU: Oh, thanks. Is the train on time?
> W CA: Yes, but it's crowded, so I'd go now to find a seat.
? Where is the conversation most likely taking place? | listening.location |
* At a train station
- At an airport
- At a bus stop
- At a travel agency
= Hỏi sân ga.
? Look at the graphic. Which platform will the man go to? | listening.graphic | d=4
* 7
- 2
- 5
- 9
= Tàu Cambridge chạy từ sân ga Bristol (7).
? What does the woman recommend? | listening.suggestion |
* Going to the train right away
- Taking a later train
- Buying a first-class ticket
- Checking the schedule online
= Đi ngay để có chỗ.

@f7_p3_12r p=3 d=4 t=media u=TEST
g: Radio Advertising Rates
g| Time slot | Hours | Cost per ad
g| Morning drive | 6–10 A.M. | $220
g| Midday | 10 A.M.–3 P.M. | $140
g| Afternoon drive | 3–7 P.M. | $200
g| Evening | 7 P.M.–midnight | $90
> W CA: Hello, I'm calling from Lakeside Fitness. We'd like to run a radio ad for our new early-morning classes.
> M AU: Certainly. When would you like it to air?
> W CA: We want people who drive to work to hear it, but the morning slot is a bit over our budget.
> M AU: Then I'd suggest the afternoon drive time. Many of the same commuters listen on their way home. I can send you a sample script if you like.
? What does the woman's business offer? | listening.detail |
* Fitness classes
- Driving lessons
- Radio equipment
- Travel services
= "I'm calling from Lakeside Fitness... our new early-morning classes".
? Look at the graphic. How much will each ad most likely cost? | listening.graphic | d=4
* $200
- $220
- $140
- $90
= Khung sáng vượt ngân sách → chọn "afternoon drive" = $200.
? What does the man offer to send? | listening.offer |
* An example of an ad script
- A contract
- A list of listeners
- A discount code
= "I can send you a sample script".
~ air, commuter, budget

@f7_p3_13r p=3 d=5 t=retail u=TEST
g: Customer Loyalty Program
g| Level | Points needed | Reward
g| Silver | 500 | Free coffee
g| Gold | 1,000 | 10% off all purchases
g| Platinum | 2,000 | Free shipping all year
g| Diamond | 5,000 | Personal shopping service
> M US: Hi, I'd like to check how many points I have on my loyalty card.
> W UK: Let me scan it. You have one thousand four hundred points.
> M US: Oh, so I'm close to the next level. I order a lot online, so that reward would really help.
> W UK: Then here's some good news. This weekend, every purchase earns double points.
? What does the man ask about? | listening.detail |
* His point balance
- A delivery date
- A product's price
- The store's hours
= "how many points I have on my loyalty card".
? Look at the graphic. Which reward does the man want? | listening.graphic | d=5
* Free shipping all year
- Free coffee
- 10% off all purchases
- Personal shopping service
= 1.400 điểm → cấp kế tiếp là Platinum (2.000) với quyền lợi miễn phí giao hàng, hợp với việc anh hay mua online.
? What will happen this weekend? | listening.detail |
* Customers will earn extra points.
- The store will be closed.
- A new product will be released.
- Shipping prices will increase.
= "every purchase earns double points".
~ loyalty card, reward, double points

// Part 4 — 10 talks
@f7_p4_01 p=4 d=2 t=retail u=TEST
> W CA: Attention, customers. Our pharmacy counter will close in thirty minutes, at eight P.M. If you need to pick up a prescription, please do so now. Also, this week only, all vitamins and supplements are buy one, get one half price. Thank you for shopping at HealthPlus.
? What will close in thirty minutes? | listening.detail |
* A pharmacy counter
- The entire store
- A parking lot
- A café
= Quầy thuốc.
? What are some listeners encouraged to do? | listening.request |
* Pick up prescriptions
- Fill out a survey
- Join a rewards program
- Visit a website
= Lấy thuốc theo đơn.
? What is on sale this week? | listening.detail |
* Vitamins
- Cosmetics
- Snacks
- Medical devices
= Vitamin và thực phẩm bổ sung.

@f7_p4_02 p=4 d=3 t=office u=TEST
> M US: Hi, Janet, this is Phil from accounting. I'm looking at your expense report for the Boston trip. Everything looks fine, but you forgot to attach the receipt for your hotel. Could you scan it and e-mail it to me by Wednesday? Then I can process your reimbursement this week.
? Who most likely is the speaker? | listening.speaker_identity | word_repeat
* An accounting employee
- A hotel receptionist
- A travel agent
- Janet's manager in Boston
= "Phil from accounting".
? What problem does the speaker mention? | listening.problem | word_repeat
* A document was not included.
- A hotel bill was too high.
- A trip was canceled.
- The report was sent to the wrong person.
= Quên đính kèm biên lai khách sạn.
? What will the speaker do after receiving the document? | listening.next_action |
* Pay the listener back for expenses
- Book a hotel in Boston
- Send Janet a new form
- Meet with Janet on Wednesday
= "process your reimbursement this week". D lặp "Wednesday".

@f7_p4_03r p=4 d=3 t=transportation u=TEST
> W AU: Attention, passengers waiting for the nine fifteen express train to Brighton. Because of a signal problem near Hayward Station, this train will depart from Platform Four instead of Platform Two. We expect a delay of about twenty minutes. If you have a connection at Brighton, please speak to a staff member at the information desk. The café on Platform Four is open until ten, by the way. We apologize for the inconvenience.
? What has caused a delay? | listening.reason |
* A signal problem
- Bad weather
- A staff shortage
- Track repairs
= "Because of a signal problem near Hayward Station".
? What change does the speaker announce? | listening.detail |
* A different platform will be used.
- A train has been cancelled.
- Tickets will be refunded.
- The train will make extra stops.
= "this train will depart from Platform Four instead of Platform Two".
? Why does the speaker say, "The café on Platform Four is open until ten, by the way"? | listening.implied_meaning | d=4
* To suggest a place to wait
- To announce a new café
- To advertise a discount
- To explain why the train is late
= Tàu trễ 20 phút, đổi sang sân ga 4 → gợi ý ngồi đợi ở quán cà phê.
~ signal, platform, inconvenience

@f7_p4_04 p=4 d=3 t=hr u=TEST
> M AU: Good morning, everyone. As part of our wellness program, we're offering free yoga classes every Wednesday at lunchtime, starting next week. The classes will take place in the large conference room on the third floor. Mats will be provided, but please bring a water bottle. Space is limited to twenty people, so sign up early on the intranet.
? What is being offered? | listening.main_idea |
* Exercise classes
- Healthy lunches
- Medical checkups
- Massage sessions
= Lớp yoga miễn phí.
? What should participants bring? | listening.request |
* A water bottle
- A yoga mat
- Comfortable shoes
- A towel
= Mang bình nước.
? Why should listeners sign up early? | listening.reason |
* Space is limited.
- Classes start tomorrow.
- A fee will be added later.
- The room is small.
= Giới hạn 20 người.

@f7_p4_05r p=4 d=3 t=media u=TEST
> M CA: You're listening to Book Talk on KRB Radio. My guest today is chef Elena Russo, whose new cookbook, Simple Seasons, came out on Tuesday. Elena's restaurant has been fully booked every night for three years. Three years! So I'm sure many listeners will want to try her recipes at home. In the second half of the show, Elena will answer questions from callers. If you'd like to ask her something, call us at 555-0190. And don't go anywhere, because we'll be giving away five signed copies of her book.
? Who is Elena Russo? | listening.speaker_identity |
* A chef
- A radio host
- A book editor
- A food critic
= "chef Elena Russo".
? What does the speaker imply when he says, "Three years!"? | listening.implied_meaning | d=5
* He is impressed by the restaurant's popularity.
- He thinks the book took too long to write.
- He has been waiting for a reservation.
- The restaurant will close soon.
= Nhấn mạnh nhà hàng kín chỗ suốt ba năm → ấn tượng về độ nổi tiếng.
? What will some listeners receive? | listening.detail |
* Signed books
- Restaurant vouchers
- Cooking lessons
- Concert tickets
= "we'll be giving away five signed copies of her book".
~ cookbook, fully booked, give away

@f7_p4_06 p=4 d=3 t=finance u=TEST
> M CA: Hello, Ms. Davis. This is Andrew from First City Bank. I'm calling about your mortgage application. We've reviewed your documents, and I'm happy to tell you it's been approved. We'd like to schedule a meeting to sign the final paperwork. Please call me back at 555-0198 to choose a time that works for you.
? Why is the speaker calling? | listening.purpose |
* To share good news about an application
- To request more documents
- To report a payment problem
- To offer a credit card
= Hồ sơ vay được duyệt.
? What does the speaker want to schedule? | listening.detail |
* A meeting to sign documents
- A home inspection
- A phone interview
- A bank tour
= Ký giấy tờ.
? What should Ms. Davis do? | listening.request |
* Return the call
- Visit a website
- Send an e-mail
- Mail a form
= Gọi lại.

@f7_p4_07r p=4 d=4 t=events u=TEST
> W UK: Hi, everyone. I want to update you on the company picnic next Saturday. We were planning to hold it at Lakeside Park, but the weather forecast now shows heavy rain all weekend. Luckily, the community center next to the park has a large hall, and they've agreed to let us use it. The kids' activities will still go ahead. The center has a gym. Lunch will be served at noon as planned. If you haven't told Hiro how many family members you're bringing, please do so by Wednesday.
? What is the speaker mainly discussing? | listening.main_idea |
* A change to a company event
- A new community center
- A weather report
- A sports competition
= Thông báo thay đổi buổi picnic công ty do trời mưa.
? Why does the speaker say, "The center has a gym"? | listening.implied_meaning | d=5
* To explain how an activity can still happen
- To invite listeners to exercise
- To recommend joining the center
- To describe a new building
= Hoạt động cho trẻ em vẫn diễn ra → vì trung tâm có phòng tập để tổ chức trong nhà.
? What should listeners tell Hiro by Wednesday? | listening.request |
* How many family members will attend
- What food they would like
- Whether they can drive
- Which activities they will lead
= "If you haven't told Hiro how many family members you're bringing, please do so by Wednesday".
~ forecast, go ahead, as planned

@f7_p4_08 p=4 d=4 t=manufacturing u=TEST
> M UK: Good afternoon, team. I have an update on the new production line. The installation is almost complete, and testing will begin on Monday. During testing, the line will run at half speed. We'll need volunteers to work overtime on Saturday to help with the final setup. If you're interested, please let your supervisor know by Thursday.
? What is the speaker mainly discussing? | listening.main_idea |
* Progress on new equipment
- A change to shift times
- A factory inspection
- Results of a product test
= Cập nhật lắp đặt dây chuyền mới.
? What does the speaker say about the testing period? | listening.detail | word_repeat
* The line will not operate at full speed.
- It will begin on Saturday.
- It will require new supervisors.
- Workers will be paid double.
= "the line will run at half speed". B lặp "Saturday" — ngày làm thêm.
? What should interested listeners do by Thursday? | listening.request | time_shift
* Inform their supervisors
- Work overtime
- Complete the installation
- Start testing the line
= "let your supervisor know by Thursday".

@f7_p4_09r p=4 d=4 t=travel u=TEST
g: City Walking Tours
g| Tour | Start time | Length
g| Old Town | 9:00 A.M. | 2 hours
g| Market Streets | 11:00 A.M. | 1.5 hours
g| River and Bridges | 2:00 P.M. | 2 hours
g| City at Night | 7:30 P.M. | 1.5 hours
> M US: Good morning, and thanks for booking with Green Step Tours. Unfortunately, our guide for the first tour of the day called in sick. So that tour will now start at the same time as the afternoon river tour, and the two groups will be combined. If that time doesn't work for you, we'll happily give you a full refund. Please remember to wear comfortable shoes. Some of the streets in the Old Town are quite steep.
? Who most likely is the speaker? | listening.speaker_identity |
* A tour company employee
- A hotel receptionist
- A city official
- A bus driver
= "thanks for booking with Green Step Tours".
? Look at the graphic. When will the Old Town tour now begin? | listening.graphic | d=4
* At 2:00 P.M.
- At 9:00 A.M.
- At 11:00 A.M.
- At 7:30 P.M.
= Tour đầu tiên trong ngày (Old Town) dời sang cùng giờ với tour sông buổi chiều → 2:00 P.M.
? What does the speaker remind the listeners to do? | listening.request |
* Wear suitable shoes
- Bring a map
- Arrive early
- Pay in cash
= "Please remember to wear comfortable shoes".
~ call in sick, combine, steep

@f7_p4_10 p=4 d=4 t=dining u=TEST
g: Today's Specials
g| Dish | Price
g| Mushroom Soup | $8
g| Grilled Chicken | $18
g| Seafood Pasta | $22
g| Vegetable Curry | $15
> M US: Good evening, and welcome to Riverside Bistro. I'm Alex, and I'll be your server tonight. Before you order, I should mention that we've run out of seafood for the pasta, so that special isn't available tonight. However, the chef recommends the dish that's priced just below it. It's very popular. I'll give you a few minutes to look at the menu.
? Who is the speaker? | listening.speaker |
* A server
- A chef
- A restaurant owner
- A food critic
= Người phục vụ.
? Look at the graphic. Which dish does the chef recommend? | listening.graphic | d=4
* Grilled Chicken
- Mushroom Soup
- Seafood Pasta
- Vegetable Curry
= Món giá ngay dưới $22 → $18.
? What will the speaker do next? | listening.next_action |
* Give the listeners time to decide
- Bring some bread
- Take their order
- Speak to the chef
= Cho vài phút xem thực đơn.
