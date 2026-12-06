// Full test 9 — Listening (Parts 1-4). TEST usage: never shown in practice.
// Part 1 — 6 photographs
@f9_p1_01 p=1 d=1 t=office u=TEST
img: A man is pouring water from a jug into a glass at a meeting table. Papers are spread out in front of him.
? _ | listening.photo_action |
* He's pouring some water.
- He's collecting some papers.
- He's washing a glass.
- He's setting up a table.
= Anh ấy rót nước vào ly.
~ jug, pour

@f9_p1_02 p=1 d=1 t=outdoors u=TEST
img: Bicycles are leaning against a stone wall in front of a café. The street is empty.
? _ | listening.photo_state | person_absent
* Some bicycles are propped against a wall.
- Cyclists are riding down a street.
- A wall is being repaired.
- Tables are being set up outside.
= Xe đạp dựa vào tường.
~ prop, lean

@f9_p1_03 p=1 d=2 t=retail u=TEST
img: A woman is scanning items at a self-checkout machine in a supermarket.
? _ | listening.photo_action |
* She's scanning some items.
- She's filling a shopping cart.
- She's stocking a shelf.
- She's handing money to a cashier.
= Cô ấy quét hàng tại máy tự thanh toán.
~ scan, self-checkout

@f9_p1_04 p=1 d=2 t=transportation u=TEST
img: Two workers in orange vests are directing traffic around a section of road that is being repaired.
? _ | listening.photo_action | related_object
* Some workers are directing traffic.
- Some workers are painting a road.
- Cars are parked along a road.
- A road is being closed with a fence.
= Công nhân điều tiết giao thông.
~ direct, vest

@f9_p1_05 p=1 d=3 t=dining u=TEST
img: Several cakes and pies are displayed in a glass case at a bakery. No one is behind the counter.
? _ | listening.photo_state | person_absent
* Some baked goods are on display.
- A baker is decorating a cake.
- Customers are lining up.
- Pies are being taken out of an oven.
= Bánh trưng bày trong tủ kính.
~ baked goods, case

@f9_p1_06 p=1 d=3 t=office u=TEST
img: A woman is kneeling to plug in a power cord under a desk. Cables run along the floor.
? _ | listening.photo_action | related_object
* She's reaching under a desk.
- She's sweeping the floor.
- She's moving a computer.
- She's cutting a cable.
= Cô ấy với tay dưới bàn cắm điện.
~ power cord, kneel

// Part 2 — 25 question-response items
@f9_p2_01 p=2 d=1 t=office u=TEST
> W AU: Where's the nearest photocopier on this floor?
? _ | listening.wh_question | wrong_wh
* Next to the kitchen.
- Fifty copies, please.
- It was fixed yesterday.
= Hỏi Where → nơi chốn.

@f9_p2_02 p=2 d=1 t=hr u=TEST
> M UK: Who's responsible for approving vacation requests?
? _ | listening.wh_question | wrong_wh
* Your department manager.
- Two weeks in August.
- To the beach.
= Hỏi Who → người.

@f9_p2_03 p=2 d=1 t=events u=TEST
> W CA: When is the deadline to register for the marathon?
? _ | listening.wh_question | wrong_wh
* The end of this month.
- Forty-two kilometers.
- In the city park.
= Hỏi When → thời hạn.

@f9_p2_04 p=2 d=1 t=dining u=TEST
> M AU: Does the lunch special come with a drink?
? _ | listening.yes_no |
* Yes, any soft drink.
- It's very special.
- I had lunch already.
= Trả lời Yes + chi tiết.

@f9_p2_05 p=2 d=2 t=travel u=TEST
> W US: Why are so many flights delayed today?
? _ | listening.wh_question | wrong_wh
* There's a storm on the east coast.
- At gate twenty.
- About three hours.
= Hỏi Why → lý do.

@f9_p2_06 p=2 d=2 t=office u=TEST
> M CA: How should I send these samples to the client?
? _ | listening.wh_question | wrong_wh
* By overnight courier.
- They're very good samples.
- To the client in Boston.
= Hỏi How → phương thức.

@f9_p2_07 p=2 d=2 t=retail u=TEST
> W UK: Would you like your receipt in the bag or with you?
? _ | listening.choice |
* In the bag is fine.
- Yes, I'd like a bag.
- It's twenty dollars.
= Chọn một.

@f9_p2_08 p=2 d=2 t=technology u=TEST
> M UK: My password expired this morning.
? _ | listening.statement |
* You can reset it on the login page.
- It's a strong password.
- This morning's meeting.
= Phản hồi bằng giải pháp.

@f9_p2_09 p=2 d=2 t=finance u=TEST
> W AU: What's the total cost of the repairs?
? _ | listening.wh_question | wrong_wh
* About four hundred dollars.
- The roof and windows.
- Next Monday.
= Hỏi chi phí.

@f9_p2_10 p=2 d=2 t=office u=TEST
> M AU: Can you pass me that stack of folders?
? _ | listening.request |
* Here you are.
- I passed the test.
- They're blue folders.
= Đưa cho.

@f9_p2_11 p=2 d=2 t=marketing u=TEST
> W CA: Which advertising agency did we hire?
? _ | listening.wh_question | wrong_wh
* The one in Chicago.
- For three months.
- A television ad.
= Hỏi Which → công ty.

@f9_p2_12 p=2 d=3 t=hr u=TEST
> M CA: Isn't Ms. Park leading the training today?
? _ | listening.negative_question |
* She asked Tom to do it.
- The training room is upstairs.
- Yes, the train is late.
= Đính chính người dẫn.

@f9_p2_13 p=2 d=3 t=transportation u=TEST
> W US: How far is the hotel from the station?
? _ | listening.wh_question | wrong_wh
* About a ten-minute walk.
- It's a nice hotel.
- At the information desk.
= Hỏi How far → khoảng cách.

@f9_p2_14 p=2 d=3 t=office u=TEST
> M UK: Why don't you ask Kate to help with the spreadsheet?
? _ | listening.suggestion |
* She's on vacation this week.
- Because it's a spreadsheet.
- I spread the news.
= Phản hồi: không được vì vắng mặt.

@f9_p2_15 p=2 d=3 t=retail u=TEST
> W UK: Who usually orders the store's inventory?
? _ | listening.wh_question | wrong_wh
* The assistant manager does.
- About once a week.
- Mostly clothing.
= Hỏi Who.

@f9_p2_16 p=2 d=3 t=events u=TEST
> M AU: The award ceremony starts at seven, doesn't it?
? _ | listening.tag_question |
* Seven thirty, actually.
- The award was gold.
- I start work at seven.
= Đính chính giờ.

@f9_p2_17 p=2 d=3 t=finance u=TEST
> W CA: Should we pay by bank transfer or by check?
? _ | listening.choice |
* Bank transfer is faster.
- I checked it twice.
- The bank is closed.
= Chọn chuyển khoản.

@f9_p2_18 p=2 d=3 t=manufacturing u=TEST
> M CA: What time does the night shift start?
? _ | listening.wh_question | wrong_wh
* At eleven P.M.
- About twenty workers.
- It shifted to the left.
= Hỏi giờ.

@f9_p2_19 p=2 d=3 t=office u=TEST
> W AU: Could you lock the office when you leave tonight?
? _ | listening.request |
* Sure, I'll be the last one here.
- It left last night.
- The lock is new.
= Đồng ý.

@f9_p2_20 p=2 d=4 t=hr u=TEST
> M UK: Why did the new hire quit after one week?
? _ | listening.wh_question | indirect
* I heard she found a job closer to home.
- He's hiring more staff.
- One week of training.
= Lý do gián tiếp.

@f9_p2_21 p=2 d=4 t=retail u=TEST
> W US: These boxes are blocking the emergency exit.
? _ | listening.statement |
* I'll move them right away.
- The exit is on the left.
- They're empty boxes.
= Phản hồi bằng hành động.

@f9_p2_22 p=2 d=4 t=office u=TEST
> M CA: Weren't the brochures supposed to arrive yesterday?
? _ | listening.negative_question | indirect
* The printer had a delay.
- They're very colorful.
- I arrived yesterday.
= Giải thích lý do chậm.

@f9_p2_23 p=2 d=4 t=events u=TEST
> W UK: Where will the team-building retreat be held?
? _ | listening.wh_question | indirect
* We're choosing between two resorts.
- For three days.
- Every employee.
= Gián tiếp: chưa quyết.

@f9_p2_24 p=2 d=4 t=technology u=TEST
> M AU: Is the new accounting software easy to use?
? _ | listening.yes_no | indirect
* The training video helps a lot.
- It's on my desk.
- I used to count.
= Gián tiếp.

@f9_p2_25 p=2 d=4 t=office u=TEST
> W CA: Let's move the filing cabinets to the storage room.
? _ | listening.suggestion |
* Is there enough space in there?
- I filed the report.
- The cabinet is metal.
= Hỏi lại về chỗ trống.

// Part 3 — 13 conversations
@f9_p3_01 p=3 d=2 t=office u=TEST
> M US: Hi, Emma. Did you hear that the company is changing its dress code?
> W AU: No, what's changing?
> M US: Starting next month, we can wear casual clothes on Fridays.
> W AU: That's great news. Is there an e-mail about it?
> M US: HR is sending one this afternoon.
? What are the speakers discussing? | listening.main_idea |
* A dress code change
- A new HR manager
- A company event
- A holiday schedule
= Thay đổi quy định trang phục.
? What will employees be able to do? | listening.detail |
* Wear casual clothes on Fridays
- Work from home on Fridays
- Leave early on Fridays
- Take Fridays off
= Mặc thường phục thứ Sáu.
? What will HR do this afternoon? | listening.next_action |
* Send an e-mail
- Hold a meeting
- Post a notice
- Hire new staff
= Gửi e-mail.

@f9_p3_02 p=3 d=2 t=retail u=TEST
> W UK: Hi, I'd like to return this blender. It's too loud.
> M CA: Sure. Do you have the receipt?
> W UK: Yes, here. I bought it three days ago.
> M CA: Thanks. Would you like a refund or store credit? If you choose credit, we'll add an extra ten percent.
? Why does the woman want to return the item? | listening.reason |
* It makes too much noise.
- It is broken.
- It is the wrong color.
- It was a gift.
= Quá ồn.
? When did the woman buy the item? | listening.detail |
* Three days ago
- Last month
- Yesterday
- A week ago
= Ba ngày trước.
? What does the man offer? | listening.offer |
* Extra store credit
- Free delivery
- A different model
- A discount coupon
= Thêm 10% nếu lấy tín dụng cửa hàng.

@f9_p3_03 p=3 d=2 t=travel u=TEST
> M AU: Hello, I'm calling about my hotel reservation for next week. I'd like to add one more night.
> W CA: Certainly. You're currently booked from Tuesday to Friday. So you'd check out on Saturday?
> M AU: Yes, exactly.
> W CA: That's no problem. The rate for Friday night is a little higher, though — one hundred sixty dollars.
? Why is the man calling? | listening.purpose |
* To extend a stay
- To cancel a reservation
- To change rooms
- To ask for directions
= Thêm một đêm.
? When will the man check out? | listening.detail |
* On Saturday
- On Friday
- On Tuesday
- On Sunday
= Trả phòng thứ Bảy.
? What does the woman mention? | listening.detail |
* A higher rate
- A free breakfast
- A room upgrade
- A late checkout fee
= Giá đêm thứ Sáu cao hơn.

@f9_p3_04 p=3 d=3 t=hr u=TEST
> W US: Michael, I'm organizing the onboarding for the three new engineers. Could you be a mentor for one of them?
> M UK: I'd be happy to. When do they start?
> W US: On the fifteenth. Mentors meet with them once a week for the first three months.
> M UK: Sounds good. Should I prepare anything?
> W US: Just a short introduction to your team's current projects.
? What does the woman ask the man to do? | listening.request |
* Be a mentor
- Interview candidates
- Lead a training
- Hire engineers
= Làm người kèm cặp.
? How often will mentors meet the new employees? | listening.detail |
* Weekly
- Daily
- Monthly
- Twice a month
= Mỗi tuần một lần.
? What should the man prepare? | listening.request |
* A project introduction
- A training manual
- A welcome gift
- A schedule
= Giới thiệu dự án hiện tại.

@f9_p3_05 p=3 d=3 t=dining u=TEST
> M CA: Hi, I'm calling to see if you have any tables available tonight for four people.
> W UK: Let me check... We have a table at six or at nine.
> M CA: Six is a bit early. Is the nine o'clock table near the window?
> W UK: Yes, it is. And the kitchen stays open until ten thirty.
> M CA: Perfect. We'll take it.
? What does the man want to do? | listening.main_idea |
* Book a table
- Order takeout
- Cancel a reservation
- Ask about a job
= Đặt bàn.
? What does the man ask about? | listening.detail |
* The table's location
- The menu
- Parking
- Prices
= Bàn gần cửa sổ.
? What time will the man's group most likely arrive? | listening.detail |
* At nine o'clock
- At six o'clock
- At ten thirty
- At seven o'clock
= Chọn chín giờ.

@f9_p3_06 p=3 d=3 t=technology u=TEST
> W AU: Jake, the shared drive is almost full. We're getting warnings every time we save a file.
> M US: I know. A lot of old project files are still on there.
> W AU: Can we move them somewhere else?
> M US: Yes, I'll archive everything older than two years to the cloud storage this afternoon.
? What problem are the speakers discussing? | listening.problem |
* A storage drive is nearly full.
- A file was deleted.
- A computer is broken.
- The Internet is slow.
= Ổ chia sẻ gần đầy.
? What does the man say about the drive? | listening.detail |
* It contains old files.
- It was recently installed.
- It has a virus.
- It is shared with clients.
= Nhiều tệp cũ.
? What will the man do this afternoon? | listening.next_action |
* Move old files
- Buy a new drive
- Delete all files
- Call IT support
= Lưu trữ tệp cũ lên đám mây.

@f9_p3_07 p=3 d=3 t=construction u=TEST
> M UK: Ms. Lee, I'm calling from Ridge Landscaping about the patio you asked us to build.
> W CA: Oh, yes. When can you start?
> M UK: Next Tuesday. But the stone you chose is no longer available. We have a similar gray stone that costs about the same.
> W CA: Could you bring a sample when you come to measure?
> M UK: Of course. I'll bring it on Friday.
? Why is the man calling? | listening.purpose |
* To discuss a project
- To request a payment
- To advertise a service
- To cancel an order
= Bàn về dự án sân lát đá.
? What problem does the man mention? | listening.problem |
* A material is unavailable.
- The price has increased.
- The weather is bad.
- A worker is sick.
= Loại đá đã hết.
? What will the man bring on Friday? | listening.next_action |
* A sample
- A contract
- An invoice
- A catalog
= Mẫu đá.

@f9_p3_08 p=3 d=4 t=office u=TEST
g: Meeting Room Availability — Thursday
g| Room | Available
g| Room A | 9:00–11:00
g| Room B | 10:00–12:00
g| Room C | 1:00–3:00
g| Room D | 3:00–5:00
> W CA: We need a room for the budget review on Thursday. It'll take about two hours.
> M AU: I have a client call until eleven thirty, so it has to be after that.
> W CA: And I need to leave at four for a doctor's appointment.
> M AU: Then there's only one room that works for both of us. I'll book it now.
? What will the speakers discuss at the meeting? | listening.main_idea |
* A budget
- A client contract
- A new hire
- A product design
= Xem xét ngân sách.
? Look at the graphic. Which room will the man book? | listening.graphic | d=4
* Room C
- Room A
- Room B
- Room D
= Sau 11:30, trước 4:00 → Room C (1–3).
? Why does the woman need to leave at four? | listening.reason |
* She has a medical appointment.
- She has a flight.
- She is picking up her child.
- She has another meeting.
= Hẹn bác sĩ.

@f9_p3_09 p=3 d=4 t=finance u=TEST
> M US: Natalie, I've been reviewing the quotes for our new office cleaning service.
> W UK: Which company is the cheapest?
> M US: Bright Clean, but their reviews mention that they often arrive late.
> W UK: That's a concern. We need someone reliable since we open at eight.
> M US: Then let's go with Sparkle Services. They're a bit more expensive, but they have great reviews.
? What are the speakers discussing? | listening.main_idea |
* Choosing a cleaning company
- Opening a new office
- Hiring a new employee
- Reducing expenses
= Chọn công ty vệ sinh.
? What concern does the woman mention? | listening.problem |
* A company may not be punctual.
- A company is too expensive.
- A company has no reviews.
- A company is located far away.
= Thường đến muộn.
? What do the speakers decide to do? | listening.next_action |
* Hire a more expensive company
- Get more quotes
- Clean the office themselves
- Hire the cheapest company
= Chọn Sparkle Services.

@f9_p3_10 p=3 d=4 t=events u=TEST
> W US: Hi, Peter. Hi, Yuki. The speaker for our annual conference just canceled. We need a replacement by Friday.
> M CA: What about Dr. Allen from the university? She spoke at a similar event last year.
> W AU: I've heard she's excellent, but she may be busy this time of year.
> W US: Yuki, could you contact her today to check?
> W AU: Sure, I'll e-mail her right after this meeting.
? What problem are the speakers discussing? | listening.problem |
* A speaker canceled.
- A venue is unavailable.
- Tickets are not selling.
- A conference was postponed.
= Diễn giả hủy.
? What concern does Yuki mention? | listening.problem |
* Dr. Allen may not be available.
- Dr. Allen is too expensive.
- Dr. Allen lives far away.
- Dr. Allen is not well known.
= Có thể bận.
? What will Yuki do after the meeting? | listening.next_action |
* Send an e-mail
- Visit the university
- Book a venue
- Call the original speaker
= E-mail cho bà Allen.

@f9_p3_11 p=3 d=4 t=retail u=TEST
g: Weekly Sales — Coffee Beans
g| Product | Bags sold
g| House Blend | 320
g| Dark Roast | 210
g| Morning Light | 95
g| Decaf | 140
> M UK: Hi, Laura. I've got this week's sales figures for our coffee beans.
> W AU: Thanks. How's the new Morning Light blend doing?
> M UK: Not well. It's our worst seller.
> W AU: Maybe customers don't know about it yet. Let's offer free samples at the counter this weekend.
? What does the woman ask about? | listening.detail |
* A new product
- Store hours
- A supplier
- Customer complaints
= Hỏi về sản phẩm mới.
? Look at the graphic. How many bags of the new blend were sold? | listening.graphic | d=4
* 95
- 320
- 210
- 140
= Morning Light bán 95 túi.
? What does the woman suggest? | listening.suggestion |
* Offering free samples
- Lowering the price
- Changing the package
- Removing the product
= Phát mẫu dùng thử.

@f9_p3_12 p=3 d=3 t=media u=TEST
> W CA: Hi, Daniel. Our newspaper wants to do a story on your bakery's fiftieth anniversary.
> M UK: That's wonderful! My grandfather opened it in 1975.
> W CA: Could we send a photographer next week to take some pictures?
> M UK: Sure. Tuesday mornings are best, when we're baking our special bread.
? Why is the woman contacting the man? | listening.purpose |
* To arrange a news story
- To order some bread
- To apply for a job
- To advertise a newspaper
= Viết bài về kỷ niệm 50 năm.
? Who opened the bakery? | listening.detail |
* The man's grandfather
- The man's father
- The man himself
- A local chef
= Ông của anh ấy.
? What does the man suggest? | listening.suggestion |
* Coming on a Tuesday morning
- Calling later
- Visiting on the weekend
- Using old photos
= Sáng thứ Ba.

@f9_p3_13 p=3 d=4 t=manufacturing u=TEST
> M AU: Carla, our largest customer just placed an order that's twice the usual size.
> W US: That's great, but can we produce that much by the deadline?
> M AU: Only if we add a weekend shift for the next three weeks.
> W US: Okay. I'll ask the staff who wants overtime and send you the list tomorrow.
? What news does the man share? | listening.main_idea |
* A customer placed a large order.
- A machine has broken.
- A new employee was hired.
- A deadline was extended.
= Đơn hàng gấp đôi.
? According to the man, what is necessary? | listening.detail |
* An additional shift
- A new supplier
- More machines
- A price increase
= Thêm ca cuối tuần.
? What will the woman do? | listening.next_action |
* Ask staff about working overtime
- Call the customer
- Order materials
- Repair equipment
= Hỏi ai muốn làm thêm.

// Part 4 — 10 talks
@f9_p4_01 p=4 d=2 t=retail u=TEST
> W AU: Good afternoon, shoppers. Our store will be closing early today, at five o'clock, for a staff training event. We apologize for the inconvenience. Tomorrow, we'll open at our usual time of nine A.M. Remember, this week only, all kitchen appliances are twenty-five percent off.
? Why will the store close early? | listening.reason |
* For staff training
- For a holiday
- For repairs
- For inventory
= Đào tạo nhân viên.
? When will the store open tomorrow? | listening.detail |
* At nine A.M.
- At ten A.M.
- At eight A.M.
- At five P.M.
= Giờ bình thường 9 giờ.
? What is on sale this week? | listening.detail |
* Kitchen appliances
- Furniture
- Clothing
- Electronics
= Đồ gia dụng nhà bếp.

@f9_p4_02 p=4 d=2 t=office u=TEST
> M CA: Hi, Susan, it's Greg. I'm calling to let you know I'm running late this morning. There's an accident on the highway and traffic isn't moving. I should be there around ten. Could you please start the team meeting without me? The agenda is in the shared folder. Thanks.
? Why is the speaker calling? | listening.purpose |
* He will be late.
- He is sick.
- He lost the agenda.
- He wants to cancel a meeting.
= Đến muộn.
? What caused the problem? | listening.reason |
* An accident
- A train delay
- Bad weather
- A car problem
= Tai nạn trên cao tốc.
? What does the speaker ask Susan to do? | listening.request |
* Begin a meeting
- Call the team
- Print the agenda
- Reschedule the meeting
= Bắt đầu cuộc họp.

@f9_p4_03 p=4 d=3 t=travel u=TEST
> W UK: Welcome aboard the Harbor Island ferry. Our crossing today will take about forty minutes. Snacks and drinks are available on the upper deck. For your safety, please stay seated while the ferry is docking. When we arrive, buses to the town center will be waiting at the pier exit.
? How long will the trip take? | listening.detail |
* About forty minutes
- About twenty minutes
- About an hour
- About two hours
= 40 phút.
? Where can listeners buy food? | listening.detail |
* On the upper deck
- At the pier exit
- At the town center
- In the lower cabin
= Tầng trên.
? What will be waiting at the pier? | listening.detail |
* Buses
- Taxis
- A tour guide
- Rental cars
= Xe buýt vào trung tâm.

@f9_p4_04 p=4 d=3 t=hr u=TEST
> M US: Good morning, everyone. I'd like to announce that Jessica Brown has been promoted to head of our customer service department. Jessica joined us five years ago and has consistently received excellent feedback from customers. She'll take over her new role on the first of next month. Please join me in congratulating her.
? What is the purpose of the announcement? | listening.purpose |
* To announce a promotion
- To introduce a new employee
- To announce a retirement
- To explain a new policy
= Thăng chức.
? What is mentioned about Jessica Brown? | listening.detail |
* She has received positive feedback.
- She is new to the company.
- She worked in sales.
- She is moving overseas.
= Nhận phản hồi xuất sắc.
? When will Jessica Brown start her new role? | listening.detail |
* Next month
- Today
- Next week
- Next year
= Ngày đầu tháng sau.

@f9_p4_05 p=4 d=3 t=media u=TEST
> W CA: You're listening to Weekend Gardening on Radio 5. Today we're talking about growing vegetables on balconies. Even with limited space, you can grow tomatoes, herbs, and lettuce in containers. Our expert, Paul Green, will share his top tips. And later, we'll be giving away a gardening kit to one lucky caller.
? What is the topic of the program? | listening.main_idea |
* Growing vegetables in small spaces
- Designing large gardens
- Cooking with herbs
- Buying houseplants
= Trồng rau trên ban công.
? Who is Paul Green? | listening.detail |
* A gardening expert
- A radio host
- A chef
- A farmer
= Chuyên gia.
? What will happen later in the program? | listening.next_action |
* A prize will be given away.
- A song will be played.
- A news report will air.
- A guest will cook.
= Tặng bộ dụng cụ làm vườn.

@f9_p4_06 p=4 d=3 t=finance u=TEST
> M AU: Hi, Ms. Patel. This is Ryan from Summit Insurance. I'm calling because your car insurance policy will expire at the end of this month. We'd like to offer you a renewal at the same rate as last year. To accept, simply reply to the e-mail we sent you this morning. If you have any questions, call me at 555-0170.
? Why is the speaker calling? | listening.purpose |
* To remind about a policy renewal
- To report an accident
- To offer a car loan
- To request a payment
= Gia hạn bảo hiểm.
? What does the speaker say about the rate? | listening.detail |
* It will stay the same.
- It will increase.
- It will decrease.
- It depends on a new review.
= Giữ nguyên.
? How can Ms. Patel accept the offer? | listening.request |
* By replying to an e-mail
- By visiting an office
- By mailing a form
- By calling a manager
= Trả lời e-mail.

@f9_p4_07 p=4 d=4 t=events u=TEST
g: Tour Schedule — Saturday
g| Time | Activity
g| 9:00 | Vineyard Tour
g| 11:00 | Wine Tasting
g| 1:00 | Lunch
g| 3:00 | Cheese Workshop
> M UK: Good morning, everyone, and welcome to Valley Vineyards. Because of the rain this morning, we'll switch the order of our first two activities. We'll start indoors, and once the weather clears, we'll head outside. Lunch will be served in the main hall as planned. Please let our staff know if you have any food allergies.
? Why is the schedule changing? | listening.reason |
* The weather is bad.
- A guide is absent.
- A room is unavailable.
- The group arrived late.
= Trời mưa.
? Look at the graphic. What will the group do at 9:00? | listening.graphic | d=4
* Wine Tasting
- Vineyard Tour
- Lunch
- Cheese Workshop
= Đổi thứ tự hai hoạt động đầu → nếm rượu lúc 9:00.
? What are listeners asked to do? | listening.request |
* Report any allergies
- Bring umbrellas
- Buy tickets
- Sign a form
= Báo dị ứng thực phẩm.

@f9_p4_08 p=4 d=4 t=office u=TEST
> W US: Hi, everyone. I want to talk about our new hybrid work schedule. Starting next month, each team will work in the office on Tuesdays, Wednesdays, and Thursdays. Mondays and Fridays will be optional remote days. To make this work, we'll be introducing a desk booking system. You'll need to reserve a desk at least one day in advance using the new app.
? What is the speaker mainly discussing? | listening.main_idea |
* A new work schedule
- A change in salary
- A new office location
- A training program
= Lịch làm việc kết hợp.
? Which days will be optional? | listening.detail |
* Mondays and Fridays
- Tuesdays and Thursdays
- Wednesdays only
- Weekends
= Thứ Hai và thứ Sáu.
? What must employees do in advance? | listening.request |
* Reserve a desk
- Submit a report
- Get approval
- Attend a meeting
= Đặt bàn trước một ngày.

@f9_p4_09 p=4 d=4 t=technology u=TEST
> M CA: Thank you for attending this product demonstration. Today, I'm going to show you the SmartScan 3000, our newest document scanner. It can scan up to sixty pages per minute and automatically sends files to your cloud storage. Many of our customers say it has saved them hours every week. After the demonstration, you'll have a chance to try it yourselves.
? What is being demonstrated? | listening.main_idea |
* A scanner
- A printer
- A laptop
- A camera
= Máy quét tài liệu.
? According to the speaker, what have customers said? | listening.detail |
* It saves time.
- It is too expensive.
- It is hard to use.
- It breaks easily.
= Tiết kiệm nhiều giờ.
? What will listeners be able to do after the demonstration? | listening.next_action |
* Try the product
- Buy the product at a discount
- Watch a video
- Fill out a survey
= Dùng thử.

@f9_p4_10 p=4 d=4 t=transportation u=TEST
g: Parking Areas — Stadium
g| Lot | Location
g| Lot A | North entrance
g| Lot B | East entrance
g| Lot C | South entrance
g| Lot D | West entrance
> W AU: Good evening, fans, and welcome to Riverside Stadium. A quick announcement before tonight's game. Lot A is now full. Drivers arriving now should use the lot by the east entrance. Also, please note that the lot by the west entrance is reserved for team buses only. After the game, extra trains will run from the stadium station until midnight.
? Look at the graphic. Which lot should drivers arriving now use? | listening.graphic | d=4
* Lot B
- Lot A
- Lot C
- Lot D
= Bãi ở lối vào phía đông → Lot B.
? What is Lot D used for? | listening.detail |
* Team buses
- Staff parking
- Disabled parking
- Motorcycles
= Dành cho xe buýt của đội.
? What will happen after the game? | listening.detail |
* Extra trains will run.
- Fireworks will be shown.
- Parking will be free.
- Buses will leave from Lot A.
= Thêm chuyến tàu.
