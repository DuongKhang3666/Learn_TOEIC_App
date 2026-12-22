// Full test 9 — Listening (Parts 1-4). TEST usage: never shown in practice.
// Part 1 — 6 photographs
@f9_p1_01 p=1 d=1 t=office u=TEST img=f9_p1_01.jpg
img: A woman in a jacket is typing on a laptop at a table. A glass of water is beside the laptop.
? _ | listening.photo_action | related_object
* She's working on a laptop.
- She's drinking from a glass.
- She's closing a laptop.
- She's taking off her jacket.
= Cô ấy đang gõ laptop. Ly nước có trong ảnh nhưng cô ấy không uống.
~ laptop, glass

@f9_p1_02 p=1 d=1 t=outdoors u=TEST img=f9_p1_02.jpg
img: Two bicycles are leaning against a brick wall in a narrow alley. Some cars are parked in the background. No one is visible.
? _ | listening.photo_state | person_absent
* Some bicycles are leaning against a wall.
- A man is locking a bicycle.
- Some cars are being towed away.
- A wall is being built.
= Không có người. Xe đạp dựa vào tường gạch (trạng thái).
~ lean against, alley

@f9_p1_03 p=1 d=2 t=retail u=TEST img=f9_p1_03.jpg
img: A row of self-checkout machines stands against a red wall in a store. A clock hangs on the wall above them. No customers are using them.
? _ | listening.photo_state | person_absent
* Some machines are lined up along a wall.
- A customer is scanning some items.
- A clock is being repaired.
- A cashier is handing over a receipt.
= Không có người → loại câu hành động. Các máy tự thanh toán xếp thành hàng dọc tường.
~ self-checkout, line up

@f9_p1_04 p=1 d=2 t=transportation u=TEST img=f9_p1_04.jpg
img: Workers are laying paving stones on a street lined with shops. Piles of stones are on the ground beside them.
? _ | listening.photo_action |
* A street is being paved.
- Some shops are being painted.
- Some workers are directing traffic.
- Cars are driving along a street.
= Công nhân đang lát đá → bị động tiếp diễn "is being paved". Không có xe chạy hay người điều khiển giao thông.
~ pave, paving stone

@f9_p1_05 p=1 d=3 t=dining u=TEST img=f9_p1_05.jpg
img: Rows of cakes and desserts with small labels are displayed on the shelves of a glass case at a bakery. No one is behind the counter.
? _ | listening.photo_state | person_absent
* Some desserts are arranged in a display case.
- A baker is decorating a cake.
- Some labels are being printed.
- A customer is pointing at a cake.
= Không có người. Bánh được xếp trong tủ kính (trạng thái).
~ dessert, label

@f9_p1_06 p=1 d=3 t=office u=TEST img=f9_p1_06.jpg
img: A large hall with a wooden floor is empty. A staircase leads up to a balcony, and a tall cabinet stands near the wall.
? _ | listening.photo_state | person_absent
* A staircase leads to an upper level.
- A floor is being polished.
- Some people are climbing the stairs.
- Some furniture is being moved in.
= Không có người → loại các câu hành động. Cầu thang dẫn lên tầng trên.
~ staircase, upper level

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
@f9_p3_01 p=3 d=3 t=office u=TEST
> M US: Hi, Emma. Did you hear that the company is changing its dress code?
> W AU: No, what's changing?
> M US: Starting next month, we can wear casual clothes on Fridays.
> W AU: That's great news. Is there an e-mail about it?
> M US: HR is sending one this afternoon.
? What are the speakers mainly discussing? | listening.main_idea | word_repeat
* A change to a workplace policy
- An e-mail from a new HR manager
- Plans for a Friday party
- A schedule for working from home
= Quy định trang phục: thứ Sáu được mặc thường phục.
? What will change next month? | listening.detail | word_repeat
* Employees may dress informally one day a week.
- Employees may work from home on Fridays.
- The office will close early on Fridays.
- HR will send e-mails every Friday.
= "we can wear casual clothes on Fridays". B, C đổi nội dung với cùng từ "Fridays".
? What does the woman ask about? | listening.detail |
* Whether there is a written announcement
- Who decided on the change
- When the change will begin
- What clothes are allowed
= "Is there an e-mail about it?"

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

@f9_p3_03r p=3 d=2 t=travel u=TEST
> M1 AU: Excuse me, we're trying to get to the Harbor Museum. Is it within walking distance?
> W CA: It's about twenty-five minutes on foot. But the number twelve bus stops right in front of it.
> M2 UK: Where can we catch the bus?
> W CA: Across the street, next to the bank. They come every ten minutes.
> M1 AU: Great, thanks. Do we need to buy tickets in advance?
> W CA: No, you can pay the driver, but you'll need exact change.
? Where do the men want to go? | listening.detail |
* To a museum
- To a bank
- To a harbor
- To a bus station
= "we're trying to get to the Harbor Museum".
? Where is the bus stop? | listening.location |
* Next to a bank
- In front of the museum
- At the end of the street
- Inside a station
= "Across the street, next to the bank".
? What does the woman say about paying for the bus? | listening.detail |
* Riders must have the exact amount.
- Tickets must be bought in advance.
- Credit cards are accepted.
- The ride is free for tourists.
= "you can pay the driver, but you'll need exact change".
~ within walking distance, exact change, in advance

@f9_p3_04 p=3 d=4 t=hr u=TEST
> W US: Michael, I'm organizing the onboarding for the three new engineers. Could you be a mentor for one of them?
> M UK: I'd be happy to. When do they start?
> W US: On the fifteenth. Mentors meet with them once a week for the first three months.
> M UK: Sounds good. Should I prepare anything?
> W US: Just a short introduction to your team's current projects.
? What does the woman ask the man to do? | listening.request |
* Support a new colleague
- Interview some engineers
- Organize an orientation day
- Lead his team's projects
= Làm mentor cho một kỹ sư mới.
? What is said about the mentoring arrangement? | listening.detail | word_repeat
* It involves weekly meetings for three months.
- It starts on the third of the month.
- It lasts for fifteen weeks.
- It requires three mentors per engineer.
= Mỗi tuần một lần trong ba tháng đầu. B, C, D lặp số "fifteenth", "three".
? What should the man prepare? | listening.request |
* An overview of current work
- A training manual
- A list of team members
- A welcome lunch
= "a short introduction to your team's current projects".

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

@f9_p3_07 p=3 d=4 t=construction u=TEST
> M UK: Ms. Lee, I'm calling from Ridge Landscaping about the patio you asked us to build.
> W CA: Oh, yes. When can you start?
> M UK: Next Tuesday. But the stone you chose is no longer available. We have a similar gray stone that costs about the same.
> W CA: Could you bring a sample when you come to measure?
> M UK: Of course. I'll bring it on Friday.
? Why is the man calling? | listening.purpose |
* To update a customer about a building project
- To offer a discount on gray stone
- To ask for a payment before Tuesday
- To cancel a landscaping order
= Gọi về sân lát đá cô đặt.
? What problem does the man mention? | listening.problem | word_repeat
* The material the woman picked cannot be supplied.
- The gray stone costs much more.
- The work cannot start until Friday.
- The patio is smaller than expected.
= Đá cô chọn không còn. B ngược: giá "about the same".
? What will the man do on Friday? | listening.next_action | time_shift
* Bring an example of a material
- Start building the patio
- Order the original stone
- Send a revised price
= Mang mẫu đá khi đến đo. Việc thi công bắt đầu thứ Ba.

@f9_p3_08r p=3 d=4 t=office u=TEST
> W1 UK: Let's talk about the new printer for our floor. We need to decide by Friday.
> M US: I've compared three models. The cheapest one is only four hundred dollars.
> W2 AU: Isn't that the one the marketing department bought last year?
> M US: Yes, why?
> W2 AU: Their printer's been out of order for the past two weeks.
> W1 UK: Then let's look at the other two. Can you send us the details of those?
> M US: Sure. I'll e-mail you both the specifications this afternoon.
? What do the speakers need to decide? | listening.main_idea |
* Which printer to buy
- Which department to move
- When to hold a meeting
- Who will repair a machine
= "Let's talk about the new printer for our floor".
? Why does the woman say, "Their printer's been out of order for the past two weeks"? | listening.implied_meaning | d=5
* To suggest that a model is unreliable
- To ask for help with a repair
- To explain why she was late
- To recommend the marketing department
= Máy rẻ nhất cùng loại phòng marketing đã mua và hỏng hai tuần → mẫu này không đáng tin.
? What will the man send? | listening.next_action |
* Product information
- A purchase order
- A repair estimate
- A budget report
= "I'll e-mail you both the specifications".
~ compare, out of order, specification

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
? What problem are the speakers discussing? | listening.problem | word_repeat
* They need someone new to give a talk.
- Dr. Allen canceled her presentation.
- The conference must be moved to Friday.
- The university cannot host the event.
= Diễn giả hủy, cần người thay trước thứ Sáu. B sai: người huỷ không phải Dr. Allen.
? Why does Yuki say, "she may be busy this time of year"? | listening.implied_meaning | implied_meaning
* To express doubt that a suggestion will work
- To explain why Dr. Allen canceled
- To recommend a different date
- To complain about Dr. Allen's fees
= Ý: lo bà Allen không nhận lời được.
? What will Yuki do after the meeting? | listening.next_action | wrong_speaker
* Write to a possible speaker
- Call the original speaker
- Visit the university
- Look for a new venue
= "I'll e-mail her right after this meeting."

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

@f9_p3_12r p=3 d=4 t=media u=TEST
g: Video Production Packages
g| Package | Length | Filming days | Price
g| Basic | 1 minute | 1 | $1,500
g| Standard | 3 minutes | 1 | $2,800
g| Premium | 3 minutes | 2 | $4,200
g| Deluxe | 5 minutes | 3 | $6,500
> W US: Hello, our hotel wants a short promotional video for our website. I saw your price list online.
> M CA: Thank you for calling. How long would you like the video to be?
> W US: Three minutes. We'd like to show both our rooms and the beach area, which is a two-hour drive from the hotel.
> M CA: Then you'll need two days of filming. I'll e-mail you a contract and our available dates.
? What will the video be used for? | listening.purpose |
* Promoting a hotel online
- Training new employees
- Selling beach property
- Announcing a renovation
= "a short promotional video for our website" (của khách sạn).
? Look at the graphic. Which package will the woman most likely choose? | listening.graphic | d=4
* Premium
- Basic
- Standard
- Deluxe
= Video 3 phút, cần 2 ngày quay → gói Premium.
? What will the man send? | listening.next_action |
* A contract
- A sample video
- A map
- An invoice
= "I'll e-mail you a contract and our available dates".
~ promotional, filming, package

@f9_p3_13r p=3 d=5 t=manufacturing u=TEST
g: Production Line Output — Last Week
g| Line | Units produced | Target
g| Line A | 4,800 | 5,000
g| Line B | 5,200 | 5,000
g| Line C | 3,900 | 5,000
g| Line D | 5,050 | 5,000
> M UK: The weekly production numbers just came in. Most lines met their targets.
> W AU: Except one. It was more than a thousand units short. That's the line where the new packaging machine was installed, right?
> M UK: Yes. The operators are still getting used to it.
> W AU: Let's ask the manufacturer to send a trainer for a few days. I'll call them this morning.
? What are the speakers discussing? | listening.main_idea |
* Production results
- A shipping delay
- Hiring new operators
- A product design
= "The weekly production numbers just came in".
? Look at the graphic. Which line has a new machine? | listening.graphic | d=5
* Line C
- Line A
- Line B
- Line D
= Thiếu hơn 1.000 đơn vị so với chỉ tiêu → Line C (3.900/5.000).
? What does the woman plan to do? | listening.next_action |
* Request training from a manufacturer
- Replace a machine
- Increase a target
- Hire more operators
= "ask the manufacturer to send a trainer... I'll call them this morning".
~ target, operator, manufacturer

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

@f9_p4_02 p=4 d=3 t=office u=TEST
> M CA: Hi, Susan, it's Greg. I'm calling to let you know I'm running late this morning. There's an accident on the highway and traffic isn't moving. I should be there around ten. Could you please start the team meeting without me? The agenda is in the shared folder. Thanks.
? Why is the speaker calling? | listening.purpose |
* To say he will arrive later than planned
- To report an accident he was involved in
- To cancel the team meeting
- To ask for directions
= Kẹt xe vì tai nạn → đến khoảng 10 giờ.
? What does the speaker ask Susan to do? | listening.request | word_repeat
* Lead a meeting until he arrives
- Move the meeting to ten
- Upload an agenda to a folder
- Call the other team members
= "start the team meeting without me". C: agenda đã có trong thư mục chung.
? What does the speaker say about the agenda? | listening.detail |
* It can be found in a shared location.
- It needs to be printed.
- It was sent by e-mail.
- It has not been written yet.
= "The agenda is in the shared folder."

@f9_p4_03r p=4 d=3 t=travel u=TEST
> W UK: Good morning, everyone, and welcome to day two of our mountain tour. Today we're driving to Silver Lake, which takes about three hours. Some of you asked about lunch yesterday. Don't worry, I've booked a table at a lovely restaurant by the lake. In the afternoon, you can take a boat ride or walk the trail around the lake. The trail is about eight kilometers. If you choose the walk, please bring water. There are no shops along the way.
? Who most likely is the speaker? | listening.speaker_identity |
* A tour guide
- A boat captain
- A restaurant owner
- A park ranger
= "welcome to day two of our mountain tour".
? What does the speaker mean when she says, "There are no shops along the way"? | listening.implied_meaning | d=4
* Walkers will not be able to buy drinks.
- The trail is far from the town.
- The tour does not include shopping.
- The listeners should buy souvenirs now.
= Dặn mang nước vì trên đường không có cửa hàng → không mua đồ uống được.
? What can listeners do in the afternoon? | listening.detail |
* Take a boat ride
- Go shopping
- Visit a museum
- Ride a horse
= "you can take a boat ride or walk the trail around the lake".
~ trail, book a table, along the way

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

@f9_p4_05r p=4 d=3 t=media u=TEST
> M US: Welcome back to Business Today. Our next story is about Brightway Foods, the snack company that announced plans this week to stop using plastic packaging by the end of next year. The company says customers have been asking for it for years. Its new paper packaging will cost about fifteen percent more to produce. But Brightway says prices in stores won't change. Some analysts doubt that. Later in the program, we'll speak with Brightway's chief executive about the plan.
? What has Brightway Foods announced? | listening.main_idea |
* A change in packaging
- A new snack product
- A merger with another company
- A price increase
= "plans... to stop using plastic packaging".
? What does the speaker imply when he says, "Some analysts doubt that"? | listening.implied_meaning | d=5
* Prices may increase after all.
- The packaging may not be paper.
- Customers do not want the change.
- The company is losing money.
= Công ty nói giá không đổi nhưng chi phí bao bì tăng 15% → một số chuyên gia cho rằng giá vẫn có thể tăng.
? What will happen later in the program? | listening.next_action |
* An interview with a company leader
- A report on the weather
- A discussion about plastic recycling
- A review of new snacks
= "we'll speak with Brightway's chief executive".
~ packaging, analyst, chief executive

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

@f9_p4_07r p=4 d=4 t=events u=TEST
> W CA: Hello, Mr. Ford. This is Nina from the Westgate Conference Center. I'm calling about your company's sales meeting on the fifteenth. You asked for a room for sixty people. The room you booked holds fifty. We have a larger room on the ground floor, but it costs two hundred dollars more for the day. It also has a better sound system. Please let me know by Friday if you'd like to switch. Otherwise, we'll keep your original booking.
? Why is the speaker calling? | listening.purpose |
* To discuss a room booking
- To confirm a payment
- To invite Mr. Ford to a meeting
- To report a broken sound system
= Gọi về đặt phòng cho cuộc họp ngày 15.
? What does the speaker imply when she says, "The room you booked holds fifty"? | listening.implied_meaning | d=5
* The booked room is too small.
- The booking was cancelled.
- The room is very popular.
- The price has been reduced.
= Cần cho 60 người mà phòng chỉ chứa 50 → phòng đã đặt quá nhỏ.
? What should the listener do by Friday? | listening.request |
* Tell the speaker his decision
- Pay a deposit
- Send a list of attendees
- Visit the conference center
= "Please let me know by Friday if you'd like to switch".
~ booking, ground floor, switch

@f9_p4_08 p=4 d=4 t=office u=TEST
> W US: Hi, everyone. I want to talk about our new hybrid work schedule. Starting next month, each team will work in the office on Tuesdays, Wednesdays, and Thursdays. Mondays and Fridays will be optional remote days. To make this work, we'll be introducing a desk booking system. You'll need to reserve a desk at least one day in advance using the new app.
? What is the speaker mainly discussing? | listening.main_idea |
* A new arrangement for office attendance
- A move to a new building
- Changes to the company's app
- A reduction in working hours
= Lịch làm việc kết hợp từ tháng sau.
? On which days must employees be in the office? | listening.detail | word_repeat
* From Tuesday to Thursday
- On Mondays and Fridays
- On Wednesdays only
- On any three days they choose
= Thứ Ba, Tư, Năm. B là ngày tuỳ chọn.
? What will employees need to do? | listening.request | time_shift
* Book a workspace by the previous day
- Download the app next month
- Get approval for remote days
- Reserve a desk on the same day
= Đặt bàn "at least one day in advance". D ngược thời gian.

@f9_p4_09r p=4 d=4 t=technology u=TEST
g: Customer Support Requests — June
g| Issue | Number of requests
g| Login problems | 420
g| Payment errors | 310
g| Slow loading | 180
g| Missing orders | 90
> M AU: Here are last month's numbers from the customer support team. As you can see, the most common problem was with logging in. We've already fixed that. It was caused by our last software update. Now I'd like the development team to focus on the second most common issue. Customers who can't pay are customers we're losing. Can someone from development give me a time estimate by tomorrow?
? Who most likely are the listeners? | listening.audience |
* Company staff
- New customers
- Software reviewers
- Bank employees
= Trình bày số liệu hỗ trợ khách hàng và giao việc cho nhóm phát triển → nhân viên công ty.
? Look at the graphic. How many requests involved the problem the speaker wants fixed next? | listening.graphic | d=4
* 310
- 420
- 180
- 90
= Vấn đề phổ biến thứ hai là lỗi thanh toán → 310 yêu cầu.
? What does the speaker ask for? | listening.request |
* A time estimate
- A software update
- A list of customers
- A new login system
= "Can someone from development give me a time estimate by tomorrow?"
~ customer support, estimate, login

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
