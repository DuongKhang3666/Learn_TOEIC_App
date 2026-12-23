// Full test 16 — Listening (Parts 1-4). TEST usage: never shown in practice.
// Part 1 — 6 photographs
@f16_p1_01 p=1 d=1 t=transportation u=TEST img=f16_p1_01.jpg
img: A man with a backpack is standing on a long covered train platform with a brick floor. Columns support the roof, and a train is on the right.
? _ | listening.photo_action |
* A man is standing on a platform.
- A man is boarding a train.
- A man is sweeping the floor.
- A man is sitting on a bench.
= Người đàn ông đứng trên sân ga.
~ platform, column

@f16_p1_02 p=1 d=2 t=general u=TEST img=f16_p1_02.jpg
img: A woman is walking beside a bicycle on a brick sidewalk in front of old buildings. A mannequin dressed in summer clothes stands outside a shop window.
? _ | listening.photo_action |
* A woman is walking with a bicycle.
- A woman is riding a bicycle on the road.
- A woman is dressing a mannequin.
- A woman is locking a door.
= Người phụ nữ dắt xe đạp, không đạp xe.
~ mannequin, sidewalk

@f16_p1_03 p=1 d=3 t=retail u=TEST img=f16_p1_03.jpg
img: Shoppers are looking at clothing in a large store. Folded T-shirts are piled on tables, and more shirts are displayed on the back wall.
? _ | listening.photo_action |
* Some clothing items are being displayed.
- Shoppers are waiting at a checkout.
- A clerk is folding shirts at a counter.
- Some shelves are being assembled.
= Quần áo được trưng bày; không thấy thanh toán.
~ display, fold

@f16_p1_04 p=1 d=3 t=travel u=TEST img=f16_p1_04.jpg
img: Several blue pedal boats are lined up on a sandy beach. A long wooden pier with white roofs stretches over the water, and snow-covered mountains are in the distance.
? _ | listening.photo_state | person_absent
* Some boats have been pulled up onto a beach.
- Some people are swimming near a pier.
- A pier is being repaired.
- Boats are racing across a lake.
= Thuyền đạp nước được kéo lên bãi cát.
~ pier, pedal boat

@f16_p1_05 p=1 d=4 t=retail u=TEST img=f16_p1_05.jpg
img: Long rows of shelves in a supermarket are completely empty. A few wooden crates sit on the top shelf, and some blue boxes are on the floor.
? _ | listening.photo_state | wrong_state
* Some shelves have been emptied.
- Some shelves are fully stocked.
- Customers are pushing shopping carts.
- Workers are unloading crates from a truck.
= Kệ trống trơn.
~ shelf, crate

@f16_p1_06 p=1 d=4 t=dining u=TEST img=f16_p1_06.jpg
img: A glass display case holds pastries, sandwiches, salads in bowls, a basket of oranges, and bottled drinks on its bottom shelf.
? _ | listening.photo_state | person_absent
* Food and drinks are being displayed in a case.
- A customer is choosing a sandwich.
- Some oranges are being peeled.
- A case is being cleaned.
= Đồ ăn và đồ uống trưng bày trong tủ kính. Không có người.
~ display case, pastry

// Part 2 — 25 question-response items
@f16_p2_01 p=2 d=1 t=office u=TEST
> M US: Who's in charge of the holiday party this year?
? _ | listening.wh_question | wrong_wh
* Tina from marketing is organizing it.
- In the main conference room.
- It was a great party.
= Hỏi Who → người phụ trách.

@f16_p2_02 p=2 d=1 t=transportation u=TEST
> W UK: When does the next shuttle to the airport leave?
? _ | listening.wh_question | wrong_wh
* In about fifteen minutes.
- From the hotel lobby.
- Two suitcases, please.
= Hỏi When.

@f16_p2_03 p=2 d=1 t=retail u=TEST
> M AU: Where can I find the printer ink?
? _ | listening.wh_question | wrong_wh
* In aisle seven, next to the paper.
- About forty dollars.
- I printed it yesterday.
= Hỏi Where.

@f16_p2_04 p=2 d=1 t=dining u=TEST
> W US: How would you like your coffee?
? _ | listening.wh_question |
* With a little milk, please.
- Every morning.
- At the café downstairs.
= Hỏi How → cách pha.

@f16_p2_05 p=2 d=2 t=hr u=TEST
> M UK: Why did Ms. Grant leave the meeting early?
? _ | listening.wh_question | wrong_wh
* She had a doctor's appointment.
- At four o'clock.
- Yes, she's the manager.
= Hỏi Why → lý do.

@f16_p2_06 p=2 d=2 t=finance u=TEST
> W CA: How much did the new copier cost?
? _ | listening.wh_question | similar_sound
* I'll have to check the invoice.
- Make ten copies, please.
- It's on the second floor.
= Trả lời gián tiếp: cần xem hóa đơn. "copies" là bẫy âm.

@f16_p2_07 p=2 d=2 t=events u=TEST
> M US: Which room is the training session in?
? _ | listening.wh_question | wrong_wh
* Room 204, I think.
- For new employees.
- It lasts two hours.
= Hỏi Which room.

@f16_p2_08 p=2 d=2 t=office u=TEST
> W AU: How long will the repairs to the lobby take?
? _ | listening.wh_question | wrong_wh
* They should be done by the end of the month.
- On the ground floor.
- A team of five workers.
= Hỏi How long → thời gian.

@f16_p2_09 p=2 d=2 t=manufacturing u=TEST
> M CA: What's causing the delay on the assembly line?
? _ | listening.wh_question |
* A machine needs a new part.
- Line up over there.
- About two hundred units.
= Hỏi What → nguyên nhân.

@f16_p2_10 p=2 d=3 t=office u=TEST
> W UK: Whose jacket is this on the chair?
? _ | listening.wh_question | wrong_wh
* I think it's Ahmed's.
- Yes, it's very warm.
- Please have a seat.
= Hỏi Whose.

@f16_p2_11 p=2 d=2 t=technology u=TEST
> M AU: Have you installed the software update yet?
? _ | listening.yes_no |
* I'll do it after lunch.
- It's a new laptop.
- Yes, the store is open.
= Chưa, sẽ làm sau bữa trưa.

@f16_p2_12 p=2 d=2 t=retail u=TEST
> W US: Is this sweater available in a larger size?
? _ | listening.yes_no |
* Let me check in the back.
- It's made of wool.
- Thirty percent off.
= Trả lời gián tiếp: để kiểm tra kho.

@f16_p2_13 p=2 d=3 t=housing u=TEST
> M UK: Did the landlord fix the heater?
? _ | listening.yes_no | similar_sound
* He's coming tomorrow morning.
- The land is very flat.
- It's too hot in here.
= Chưa, mai mới đến. "land" bẫy âm.

@f16_p2_14 p=2 d=3 t=dining u=TEST
> W CA: Would you prefer a table inside or on the patio?
? _ | listening.choice |
* Outside, since it's so nice today.
- Yes, for four people.
- The menu looks great.
= Câu lựa chọn → chọn một.

@f16_p2_15 p=2 d=3 t=shipping u=TEST
> M US: Should we send the samples by express mail or regular post?
? _ | listening.choice |
* The client needs them by Thursday.
- I sent it already.
- Yes, at the post office.
= Gián tiếp: cần trước thứ Năm → gửi nhanh.

@f16_p2_16 p=2 d=3 t=office u=TEST
> W AU: Could you help me move these boxes to the storage room?
? _ | listening.request |
* Sure, just give me a minute.
- They're very large rooms.
- I stored the files online.
= Đồng ý giúp.

@f16_p2_17 p=2 d=3 t=events u=TEST
> M CA: Can you send me the guest list for the reception?
? _ | listening.request |
* I'm still waiting for a few replies.
- It was a great reception.
- At the front desk.
= Gián tiếp: danh sách chưa xong.

@f16_p2_18 p=2 d=3 t=marketing u=TEST
> W UK: Why don't we ask customers for feedback on the new logo?
? _ | listening.suggestion |
* That's a good idea. I'll prepare a survey.
- Because it's blue.
- I didn't log in.
= Đồng ý đề xuất. "log in" bẫy âm.

@f16_p2_19 p=2 d=3 t=travel u=TEST
> M US: Let's take the train to the conference instead of driving.
? _ | listening.suggestion |
* Sure, then we can work on the way.
- The conference room is full.
- I trained him last year.
= Đồng ý đi tàu. "trained" bẫy âm.

@f16_p2_20 p=2 d=4 t=office u=TEST
> W CA: The air conditioning on the fifth floor isn't working.
? _ | listening.statement |
* I'll call the maintenance department.
- Five floors in total.
- It's working on a new project.
= Câu trần thuật → phản ứng xử lý.

@f16_p2_21 p=2 d=4 t=finance u=TEST
> M AU: Our quarterly sales were higher than we expected.
? _ | listening.statement |
* The new advertising campaign must have helped.
- Every three months.
- I expect him at noon.
= Giải thích lý do doanh số cao.

@f16_p2_22 p=2 d=4 t=hr u=TEST
> W US: Didn't you already submit your vacation request?
? _ | listening.negative_question |
* Yes, but I need to change the dates.
- It was a relaxing vacation.
- Submit it by Friday.
= Câu phủ định → trả lời Yes + bổ sung.

@f16_p2_23 p=2 d=4 t=retail u=TEST
> M UK: Isn't the bookstore closed on Sundays?
? _ | listening.negative_question |
* Not anymore. It opens at noon now.
- I'd like to buy that book.
- Close the door, please.
= Không còn đóng nữa.

@f16_p2_24 p=2 d=5 t=technology u=TEST
> W AU: The new phones will be delivered this week, won't they?
? _ | listening.tag_question |
* The supplier said next Monday.
- I'll phone you later.
- They have large screens.
= Gián tiếp: thứ Hai tuần sau.

@f16_p2_25 p=2 d=5 t=office u=TEST
> M CA: Do you know where the spare projector is kept?
? _ | listening.indirect_question |
* Ms. Patel borrowed it this morning.
- Keep the receipt.
- It projects very clearly.
= Gián tiếp: cô Patel đã mượn.

// Part 3 — 13 conversations
@f16_p3_01 p=3 d=2 t=office u=TEST
> W US: Hi, Peter. Did you hear that the parking garage will be closed next week?
> M UK: No, I didn't. Why?
> W US: They're repainting the lines and fixing the lights. Staff can park at the shopping center across the street.
> M UK: That's a long walk in the rain. I think I'll take the bus instead.
? What are the speakers discussing? | listening.main_idea |
* A parking garage closure
- A new bus route
- A shopping center opening
- A building renovation
= Bãi đỗ xe đóng cửa.
? Where can staff park next week? | listening.detail |
* At a shopping center
- On the street
- In a nearby park
- At a train station
= Trung tâm mua sắm bên kia đường.
? What does the man say he will do? | listening.next_action |
* Take a bus
- Walk to work
- Work from home
- Share a ride
= Đi xe buýt.
~ parking garage, repaint

@f16_p3_02 p=3 d=2 t=dining u=TEST
> M AU: Hello, I'd like to order a birthday cake for Saturday. Something for about twenty people.
> W CA: Of course. We have chocolate, vanilla, and lemon. Would you like a message written on it?
> M AU: Yes, "Happy 60th, Dad." And chocolate, please.
> W CA: Great. You can pick it up anytime after ten on Saturday. We'll need a twenty-dollar deposit today.
? Who most likely is the woman? | listening.speaker |
* A bakery employee
- A restaurant chef
- A party planner
- A café customer
= Nhân viên tiệm bánh.
? What will be written on the cake? | listening.detail |
* A birthday message
- A company name
- The man's name
- A wedding date
= Chúc mừng sinh nhật 60 tuổi.
? What does the man need to pay today? | listening.detail |
* A deposit
- The full price
- A delivery fee
- A tip
= Đặt cọc 20 đô.
~ deposit, pick up

@f16_p3_03 p=3 d=3 t=manufacturing u=TEST
> W UK: Carlos, Dmitri, the safety inspector is coming on Thursday.
> M US: Is the new fire exit sign installed yet?
> M CA: Yes, I put it up yesterday. But the first-aid kit in the warehouse is missing some supplies.
> W UK: Then please order them today. I want everything ready before the inspection.
? What will happen on Thursday? | listening.detail |
* An inspection
- A training session
- A product launch
- A delivery
= Thanh tra an toàn đến.
? What problem is mentioned? | listening.problem |
* A kit is not complete.
- A sign is broken.
- A door is locked.
- A machine is noisy.
= Hộp sơ cứu thiếu đồ.
? What does the woman ask the men to do? | listening.request |
* Order supplies
- Install a sign
- Clean the warehouse
- Call the inspector
= Đặt mua đồ hôm nay.
~ inspection, first-aid kit

@f16_p3_04 p=3 d=3 t=travel u=TEST
> M UK: Excuse me, I booked a room with a view of the ocean, but my room faces the parking lot.
> W AU: I'm very sorry, sir. Let me check. Yes, I see the problem. All ocean-view rooms are full tonight.
> M UK: That's disappointing.
> W AU: I can move you tomorrow morning, and tonight's breakfast is on us.
? Why is the man unhappy? | listening.problem |
* He did not get the room he reserved.
- His room is too noisy.
- His bill is incorrect.
- His key does not work.
= Không được phòng hướng biển.
? Where does the conversation most likely take place? | listening.location |
* At a hotel
- At a parking garage
- At a travel agency
- At a beach café
= Khách sạn.
? What does the woman offer? | listening.offer |
* A free meal
- A refund
- A parking pass
- A room upgrade tonight
= Bữa sáng miễn phí.
~ ocean view, on us

@f16_p3_05 p=3 d=3 t=hr u=TEST
> W CA: Hi, Jason. I'm putting together the schedule for the new-employee orientation.
> M US: How many people are starting?
> W CA: Eight. They start on the first of the month. Could you give a talk about our computer security rules?
> M US: Sure. I'll need about thirty minutes and a projector.
? What is the woman preparing? | listening.main_idea |
* An orientation schedule
- A job advertisement
- A security report
- A computer order
= Lịch định hướng nhân viên mới.
? How many people will start? | listening.detail |
* Eight
- Three
- Thirty
- Ten
= Tám người.
? What does the man say he needs? | listening.detail |
* A projector
- A printed guide
- A larger room
- A microphone
= Máy chiếu.
~ orientation, security

@f16_p3_06 p=3 d=4 t=retail u=TEST
> M AU: Excuse me, I bought this blender last week, but it makes a loud noise.
> W US: I'm sorry about that. Do you have your receipt?
> M AU: Here it is. I'd like a different model, if possible.
> W US: Well, the one next to it is on sale this week.
? What is the problem with the blender? | listening.problem |
* It is noisy.
- It is too small.
- It does not turn on.
- It is missing a part.
= Kêu to.
? What does the woman ask for? | listening.request |
* A receipt
- A phone number
- A credit card
- A warranty card
= Hóa đơn.
? What does the woman imply when she says, "the one next to it is on sale this week"? | listening.implied_meaning | d=5
* The man could choose a cheaper model.
- The store has no more blenders.
- The man should wait until next week.
- The sale ends today.
= Gợi ý chọn mẫu đang giảm giá.
~ blender, receipt

@f16_p3_07 p=3 d=3 t=events u=TEST
> W UK: Hi, I'm calling about the cooking class on Saturday. Is there still space?
> M CA: Yes, we have two spots left. It's an Italian pasta class.
> W UK: Wonderful. Do I need to bring anything?
> M CA: Just an apron. We provide all the ingredients and tools.
? What is the woman calling about? | listening.purpose |
* A cooking class
- A restaurant reservation
- A grocery order
- A job opening
= Lớp nấu ăn.
? How many spots are left? | listening.detail |
* Two
- One
- Four
- Six
= Còn hai chỗ.
? What should the woman bring? | listening.detail |
* An apron
- Ingredients
- A knife
- A recipe
= Tạp dề.
~ apron, ingredient

@f16_p3_08 p=3 d=4 t=technology u=TEST
> M US: Hi, Lisa. The video call with the Seoul office keeps freezing.
> W AU: Our Internet has been slow all morning. The provider is doing some repairs.
> M US: The call is really important. We're finalizing the contract.
> W AU: You could use the meeting room on the third floor. It has its own connection.
? What problem does the man have? | listening.problem |
* A video call is not working well.
- He missed a flight to Seoul.
- A contract was lost.
- His computer is broken.
= Cuộc gọi video bị đứng hình.
? Why is the Internet slow? | listening.reason |
* Repairs are being made.
- Too many people are online.
- A bill was not paid.
- A cable was cut.
= Nhà cung cấp đang sửa chữa.
? What does the woman suggest? | listening.suggestion |
* Using a different room
- Calling back tomorrow
- Sending an e-mail
- Buying a new router
= Dùng phòng họp tầng 3.
~ freeze, finalize

@f16_p3_09 p=3 d=4 t=finance u=TEST
> W CA: Mark, the bank just called. They want to meet about our business loan application.
> M UK: That's good news. When?
> W CA: Tomorrow at nine. They want to see our sales figures for the last three years.
> M UK: I'm flying to Denver tonight.
> W CA: OK, I'll go alone and take the reports.
? What are the speakers discussing? | listening.main_idea |
* A loan application
- A new bank account
- A sales conference
- A business trip
= Đơn vay vốn.
? What does the bank want to see? | listening.detail |
* Sales figures
- Tax forms
- A business plan
- Employee records
= Doanh số ba năm.
? Why does the man say, "I'm flying to Denver tonight"? | listening.implied_meaning | d=5
* To indicate he cannot attend the meeting
- To ask for a ride to the airport
- To suggest moving the meeting to Denver
- To explain why the reports are late
= Ngụ ý không dự họp được.
~ loan, figures

@f16_p3_10 p=3 d=4 t=marketing u=TEST
> M AU: Thanks for joining us, Rachel and Hiro. We need ideas for the summer advertising campaign.
> W US: Our customers are mostly young. We should focus on social media.
> M CA: I agree. We could also work with some popular online creators.
> M AU: Good. Hiro, can you make a list of creators and their prices by Friday?
? What are the speakers discussing? | listening.main_idea |
* An advertising campaign
- A new product
- A customer complaint
- A staff schedule
= Chiến dịch quảng cáo hè.
? What does the woman say about the customers? | listening.detail |
* They are mostly young.
- They prefer print ads.
- They live overseas.
- They want lower prices.
= Phần lớn là người trẻ.
? What is Hiro asked to do? | listening.request |
* Prepare a list
- Design an advertisement
- Call some customers
- Update a website
= Lập danh sách người sáng tạo nội dung.
~ campaign, creator

@f16_p3_11 p=3 d=4 t=travel u=TEST
g: Bus Tours — Weekday Departures
g| Tour | Departs | Length
g| City Highlights | 9:00 A.M. | 3 hours
g| Harbor & Markets | 10:30 A.M. | 4 hours
g| Old Town Walk | 1:00 P.M. | 2 hours
g| Night Lights | 7:00 P.M. | 2 hours
> W UK: Hi, I'd like to take a tour today. I have a meeting at four o'clock this afternoon, though.
> M US: Then you could take the Old Town tour. It'll finish in time.
> W UK: Actually, I'd like to see the harbor. Is there a tour that ends before three?
> M US: Yes, and it leaves in twenty minutes. You can buy a ticket right here.
? Why does the woman have limited time? | listening.reason |
* She has a meeting.
- She has a flight.
- She has a dinner reservation.
- She is meeting a friend.
= Họp lúc 4 giờ chiều.
? Look at the graphic. Which tour will the woman most likely take? | listening.graphic | d=4
* Harbor & Markets
- City Highlights
- Old Town Walk
- Night Lights
= Muốn xem cảng, kết thúc trước 3 giờ → 10:30 + 4 giờ = 2:30.
? What does the man say the woman can do? | listening.detail |
* Buy a ticket now
- Get a discount
- Change the tour later
- Join a group online
= Mua vé ngay tại đây.
~ tour, harbor

@f16_p3_12 p=3 d=5 t=office u=TEST
g: Office Supply Order
g| Item | Quantity
g| Printer paper | 20 boxes
g| Pens | 10 packs
g| Folders | 15 packs
g| Sticky notes | 30 packs
> M CA: Amy, I'm checking our supply order before I send it.
> W CA: Did you include the pens? We're almost out.
> M CA: Yes. But I think we ordered too many of something. We still have a lot of sticky notes from last month.
> W CA: Then cut that number in half.
? What does the woman ask about? | listening.detail |
* Pens
- Folders
- Paper
- Envelopes
= Hỏi về bút.
? Look at the graphic. Which quantity will be changed? | listening.graphic | d=4
* 30 packs
- 20 boxes
- 10 packs
- 15 packs
= Giấy ghi chú còn nhiều → giảm 30 gói.
? What will the new quantity most likely be? | listening.inference |
* 15 packs
- 10 packs
- 20 packs
- 60 packs
= Giảm một nửa: 30 → 15.
~ supply order, sticky note

@f16_p3_13 p=3 d=5 t=housing u=TEST
g: Building Directory
g| Floor | Office
g| 1 | Reception
g| 2 | Legal Department
g| 3 | Human Resources
g| 4 | Accounting
> W AU: Excuse me, I have an interview for a job in the accounting department.
> M UK: Welcome. You'll need to sign in here first. Here's your visitor badge.
> W AU: Thank you. Should I take the elevator?
> M UK: The elevator is being serviced, so please use the stairs at the end of the hall.
? Why is the woman visiting the building? | listening.purpose |
* For a job interview
- To deliver a package
- To meet a lawyer
- To fix an elevator
= Phỏng vấn xin việc.
? Look at the graphic. Which floor will the woman go to? | listening.graphic | d=4
* Floor 4
- Floor 1
- Floor 2
- Floor 3
= Phòng kế toán → tầng 4.
? Why should the woman use the stairs? | listening.reason |
* The elevator is under maintenance.
- The office is on the first floor.
- The elevator is crowded.
- The stairs are faster.
= Thang máy đang bảo trì.
~ visitor badge, sign in

// Part 4 — 10 talks
@f16_p4_01 p=4 d=2 t=transportation u=TEST
> W US: Attention, passengers. The ten-fifteen express train to Riverside has been delayed by about twenty minutes because of a signal problem. We apologize for the delay. Passengers who need to arrive sooner may take the local train on platform three, which leaves in five minutes. Free coffee is available at the station café for all ticket holders.
? What is the reason for the delay? | listening.reason |
* A signal problem
- Bad weather
- A missing driver
- Track repairs
= Trục trặc tín hiệu.
? What can passengers do to arrive sooner? | listening.suggestion |
* Take a different train
- Take a bus
- Buy an express ticket
- Use another station
= Đi tàu thường ở sân ga 3.
? What is offered to ticket holders? | listening.offer |
* Free coffee
- A discount on tickets
- A free newspaper
- Seat upgrades
= Cà phê miễn phí.
~ express, signal

@f16_p4_02 p=4 d=3 t=office u=TEST
> M UK: Hi, Diana, it's Jake from the design team. I've looked at the brochure draft you sent. The photos are excellent. But the client asked for the company's new address to be on the back page. It still shows the old one. Well, we have until Thursday. Could you send me an updated version before then?
? What does the speaker like about the brochure? | listening.detail |
* The photos
- The colors
- The paper
- The title
= Ảnh rất đẹp.
? What problem does the speaker mention? | listening.problem |
* An address is out of date.
- A photo is blurry.
- A page is missing.
- The price is wrong.
= Địa chỉ cũ.
? Why does the speaker say, "we have until Thursday"? | listening.implied_meaning | d=5
* To show that there is still time to make a change
- To complain about a short deadline
- To cancel a meeting
- To ask for a later deadline
= Còn thời gian để sửa.
~ brochure, draft

@f16_p4_03 p=4 d=3 t=media u=TEST
> W AU: You're listening to Morning Business on City Radio. Our guest today is Tom Becker, the owner of Becker Bikes. Tom started his company in his garage ten years ago, and now he has five stores across the state. Today, he'll talk about how small businesses can grow without borrowing money. Later, listeners can call in with their questions.
? Who is Tom Becker? | listening.detail |
* A business owner
- A radio host
- A bank manager
- A professional cyclist
= Chủ cửa hàng xe đạp.
? Where did Tom Becker start his business? | listening.detail |
* In his garage
- In a shopping mall
- At a university
- In another state
= Trong nhà để xe.
? What can listeners do later? | listening.next_action |
* Call with questions
- Enter a contest
- Visit a store
- Download a podcast
= Gọi điện hỏi.
~ owner, borrow

@f16_p4_04 p=4 d=3 t=retail u=TEST
> M CA: Attention, Greenway Market shoppers. Today only, all fresh fruit in our produce section is twenty-five percent off. And don't forget to sign up for our free rewards card at the customer service desk. Card holders receive a five-dollar coupon every month. Thank you for shopping at Greenway Market.
? Where is the announcement being made? | listening.location |
* At a grocery store
- At a farm
- At a restaurant
- At a bank
= Siêu thị.
? What is on sale today? | listening.detail |
* Fresh fruit
- Bakery items
- Frozen foods
- Dairy products
= Trái cây tươi giảm 25%.
? What do rewards card holders receive? | listening.detail |
* A monthly coupon
- Free delivery
- A birthday gift
- Early store hours
= Phiếu 5 đô mỗi tháng.
~ produce, rewards card

@f16_p4_05 p=4 d=4 t=hr u=TEST
> W UK: Good morning, everyone. Before we start, I want to talk about the new time-tracking system. Starting next Monday, everyone will record their hours using the app on their phone instead of the paper forms. I know some of you prefer paper. But the app is quite simple. I'll hold a short training session this Thursday afternoon for anyone who wants it.
? What is the main topic of the talk? | listening.main_idea |
* A new way to record work hours
- A change in salaries
- A new phone policy
- A schedule for vacations
= Hệ thống chấm công mới.
? What does the speaker imply when she says, "But the app is quite simple"? | listening.implied_meaning | d=5
* Employees should not worry about using the app.
- The app will be replaced soon.
- The paper forms are better.
- The training is not necessary for her.
= Trấn an: app dễ dùng.
? What will happen on Thursday? | listening.detail |
* A training session
- A system update
- A staff meeting
- A deadline for forms
= Buổi hướng dẫn.
~ time-tracking, record

@f16_p4_06 p=4 d=3 t=travel u=TEST
> M US: Welcome aboard, everyone. My name is Sam, and I'll be your guide on today's river cruise. We'll travel about ten kilometers along the river and stop at the old mill for lunch. Please stay seated while the boat is moving. If you'd like to take photos, the best place is on the upper deck. Drinks are available at the bar on the lower level.
? Who is the speaker? | listening.speaker |
* A tour guide
- A ship captain
- A photographer
- A restaurant server
= Hướng dẫn viên.
? Where will the group have lunch? | listening.detail |
* At an old mill
- On the boat
- At a hotel
- In a park
= Ở cối xay cũ.
? According to the speaker, where is the best place to take photos? | listening.detail |
* On the upper deck
- At the bar
- At the mill
- On the lower level
= Tầng trên.
~ cruise, deck

@f16_p4_07 p=4 d=4 t=events u=TEST
> W CA: Thank you all for coming to the opening of our new public library. This building took two years to build, and it uses solar energy for most of its power. The library has more than fifty thousand books and a large children's area. I'd especially like to thank the volunteers who helped move all the books from the old building. Now, please join me in the lobby for some refreshments.
? What event is taking place? | listening.main_idea |
* The opening of a library
- A book sale
- A volunteer meeting
- A school graduation
= Khai trương thư viện.
? What is mentioned about the building? | listening.detail |
* It uses solar energy.
- It used to be a school.
- It has a café.
- It was built in one year.
= Dùng năng lượng mặt trời.
? Who does the speaker thank? | listening.detail |
* Volunteers
- Architects
- City officials
- Authors
= Tình nguyện viên.
~ solar energy, refreshments

@f16_p4_08 p=4 d=4 t=finance u=TEST
> M AU: Hello, this is Victor from Lakeside Bank, calling for Ms. Emma Ross. We noticed a large purchase on your credit card from an online store this morning. If you made this purchase, there's nothing you need to do. Well, it's not your usual kind of purchase. If you don't recognize it, please call us right away at 555-0140. You can reach us twenty-four hours a day.
? Why is the speaker calling? | listening.purpose |
* To check on a card purchase
- To offer a new credit card
- To remind about a payment
- To announce new bank hours
= Xác minh giao dịch thẻ.
? Why does the speaker say, "it's not your usual kind of purchase"? | listening.implied_meaning | d=5
* To explain why the bank is concerned
- To recommend a different store
- To ask for a refund
- To praise the listener's choice
= Giải thích vì sao ngân hàng nghi ngờ.
? What should the listener do if she does not recognize the purchase? | listening.request |
* Call the bank
- Visit a branch
- Contact the store
- Cancel her order online
= Gọi ngay cho ngân hàng.
~ purchase, recognize

@f16_p4_09 p=4 d=4 t=events u=TEST
g: Conference Program — Day 2
g| Time | Session
g| 9:00 | Keynote: Future of Retail
g| 10:30 | Online Sales Strategies
g| 1:00 | Customer Service Panel
g| 3:00 | Supply Chain Workshop
> W US: Good morning, everyone, and welcome to day two of the Retail Leaders Conference. I have one change to announce. The speaker for the customer service panel has a flight delay, so that session will switch places with the workshop. So the panel will now start at three. Lunch will be served in the main hall at noon.
? What problem does the speaker mention? | listening.problem |
* A speaker's flight is delayed.
- A room is not available.
- A workshop was canceled.
- Lunch will be late.
= Diễn giả bị trễ chuyến bay.
? Look at the graphic. What will begin at 1:00? | listening.graphic | d=4
* Supply Chain Workshop
- Customer Service Panel
- Online Sales Strategies
- Keynote: Future of Retail
= Hai phiên đổi chỗ → workshop lên 1 giờ.
? Where will lunch be served? | listening.detail |
* In the main hall
- In the lobby
- In a nearby restaurant
- In the workshop room
= Sảnh chính.
~ panel, switch

@f16_p4_10 p=4 d=5 t=retail u=TEST
g: Customer Ratings — Coffee Makers
g| Model | Rating
g| Brew One | 4.8
g| Easy Pour | 4.1
g| Max Brew | 3.6
g| Quick Cup | 2.9
> M UK: Let's look at the customer ratings for our coffee makers. The top model is doing very well, so we'll keep it as it is. However, I'm worried about the model with the lowest rating. Most customers say it leaks. Our engineers will redesign that model, and we'll stop selling it until the new version is ready.
? What is the speaker mainly discussing? | listening.main_idea |
* Customer ratings for products
- A new coffee shop
- Sales targets
- A hiring plan
= Đánh giá của khách hàng.
? Look at the graphic. Which model will be redesigned? | listening.graphic | d=4
* Quick Cup
- Brew One
- Easy Pour
- Max Brew
= Điểm thấp nhất → Quick Cup.
? What problem do customers report? | listening.problem |
* The product leaks.
- The product is too expensive.
- The product is too loud.
- The product is hard to clean.
= Bị rò nước.
~ rating, leak
