// Full test 20 — Listening (Parts 1-4). TEST usage: never shown in practice.
// Part 1 — 6 photographs
@f20_p1_01 p=1 d=1 t=retail u=TEST img=f20_p1_01.jpg
img: A vendor is arranging green vegetables on a wooden cart with wheels at an outdoor market. Clothes are hanging at a stall behind him.
? _ | listening.photo_action |
* A vendor is arranging some vegetables.
- A vendor is folding some clothes.
- A cart is being pushed down a street.
- Some vegetables are being cooked.
= Người bán đang sắp xếp rau trên xe đẩy.
~ vendor, cart

@f20_p1_02 p=1 d=2 t=travel u=TEST img=f20_p1_02.jpg
img: A long hallway with a green carpet runner has tall bookcases along the left wall. Chandeliers hang from a dark wooden ceiling. No one is in the hallway.
? _ | listening.photo_state | person_absent
* A carpet runs the length of a hallway.
- Some books are being placed on shelves.
- A light fixture is being installed.
- A man is walking down a corridor.
= Thảm trải dọc hành lang; không có người.
~ carpet, chandelier

@f20_p1_03 p=1 d=2 t=office u=TEST img=f20_p1_03.jpg
img: A gray office printer sits on a wooden desk. A keyboard and a pair of scissors can be seen behind it.
? _ | listening.photo_state | person_absent
* A machine has been placed on a desk.
- Someone is printing a document.
- A printer is being repaired.
- Some paper is being cut with scissors.
= Máy in đặt trên bàn; không có người.
~ printer, desk

@f20_p1_04 p=1 d=3 t=transportation u=TEST img=f20_p1_04.jpg
img: A long row of white and blue boats is tied up along the edge of the water. Masts and lampposts stand against a pale evening sky.
? _ | listening.photo_state | person_absent
* Some boats are lined up in a row.
- Some boats are sailing out of a harbor.
- A boat is being painted.
- Fishermen are unloading their catch.
= Thuyền neo thành hàng.
~ moor, harbor

@f20_p1_05 p=1 d=4 t=shipping u=TEST img=f20_p1_05.jpg
img: A white ship with black stripes is docked in front of tall buildings in a harbor. Another boat is behind it, and the water is calm.
? _ | listening.photo_state | person_absent
* A ship is docked in front of some buildings.
- A ship is passing under a bridge.
- Some passengers are waving from a deck.
- Cargo is being lifted by a crane.
= Tàu neo trước các tòa nhà.
~ dock, deck

@f20_p1_06 p=1 d=5 t=travel u=TEST img=f20_p1_06.jpg
img: On a stone terrace by the sea, several people are relaxing in colorful folding chairs under large white umbrellas. Some empty chairs stand in the front.
? _ | listening.photo_action | wrong_action
* Some people are relaxing under umbrellas.
- Some people are folding up umbrellas.
- Some people are swimming in the sea.
- Waiters are serving food on the terrace.
= Mọi người thư giãn dưới ô; không ai gấp ô hay bơi.
~ terrace, folding chair

// Part 2 — 25 question-response items
@f20_p2_01 p=2 d=1 t=office u=TEST
> W UK: Who's picking up the visitors from the airport?
? _ | listening.wh_question | wrong_wh
* Jonas is.
- At around four this afternoon.
- They're flying in from Oslo.
= Hỏi Who.

@f20_p2_02 p=2 d=1 t=retail u=TEST
> M US: When does the store open on Saturdays?
? _ | listening.wh_question | wrong_wh
* At nine.
- On the corner of Fifth and Main.
- Yes, it's open every day.
= Hỏi When.

@f20_p2_03 p=2 d=1 t=travel u=TEST
> W CA: Where's the nearest subway station?
? _ | listening.wh_question | wrong_wh
* Two blocks north.
- The trains run every ten minutes.
- I bought a weekly ticket.
= Hỏi Where.

@f20_p2_04 p=2 d=1 t=dining u=TEST
> M AU: What would you like to drink?
? _ | listening.wh_question | wrong_wh
* Just water, thanks.
- I'd like a table for two people.
- We ate there last Friday night.
= Hỏi What.

@f20_p2_05 p=2 d=2 t=hr u=TEST
> W US: Why did Mr. Sato leave the company?
? _ | listening.wh_question | wrong_wh
* He moved abroad.
- He left at five o'clock yesterday.
- The company is very large.
= Hỏi Why.

@f20_p2_06 p=2 d=2 t=finance u=TEST
> M UK: How much is the registration fee?
? _ | listening.wh_question | wrong_wh
* Fifty dollars.
- You can register on our website.
- It was a very interesting conference.
= Hỏi How much.

@f20_p2_07 p=2 d=2 t=technology u=TEST
> W AU: Which laptop should I buy?
? _ | listening.wh_question |
* What will you use it for?
- I bought mine at the electronics store.
- It has a very long battery life.
= Hỏi lại mục đích.

@f20_p2_08 p=2 d=2 t=events u=TEST
> M CA: How long will the awards ceremony last?
? _ | listening.wh_question | wrong_wh
* About two hours.
- In the hotel ballroom on Friday.
- She won first prize last year.
= Hỏi How long.

@f20_p2_09 p=2 d=2 t=shipping u=TEST
> W UK: What's the tracking number for the order?
? _ | listening.wh_question |
* It's on the receipt.
- The order was placed on Tuesday.
- We ship to more than fifty countries.
= Gián tiếp: xem hóa đơn.

@f20_p2_10 p=2 d=3 t=office u=TEST
> M US: Whose car is parked in the loading zone?
? _ | listening.wh_question | wrong_wh
* I'll go check.
- The truck is loading boxes now.
- It's a new car with a sunroof.
= Gián tiếp: để đi xem.

@f20_p2_11 p=2 d=2 t=retail u=TEST
> W CA: Do you have this jacket in black?
? _ | listening.yes_no |
* Only in brown.
- It's a very warm winter jacket.
- Black coffee, please.
= Chỉ có màu nâu.

@f20_p2_12 p=2 d=2 t=travel u=TEST
> M AU: Is breakfast included in the room rate?
? _ | listening.yes_no |
* Yes, it is.
- The rooms are on the third floor.
- I usually eat eggs for breakfast.
= Có.

@f20_p2_13 p=2 d=3 t=hr u=TEST
> W US: Have you finished the performance reviews?
? _ | listening.yes_no |
* Almost.
- The performance starts at eight.
- I reviewed the movie yesterday.
= Gần xong.

@f20_p2_14 p=2 d=3 t=dining u=TEST
> M UK: Would you like to eat here or take it to go?
? _ | listening.choice |
* To go, please.
- Yes, I'd like that very much.
- The food here is delicious.
= Chọn mang đi.

@f20_p2_15 p=2 d=3 t=office u=TEST
> W AU: Should we meet in my office or in the conference room?
? _ | listening.choice |
* Your office is fine.
- Yes, we should meet soon.
- The conference was last week in Rome.
= Chọn phòng cô ấy.

@f20_p2_16 p=2 d=3 t=technology u=TEST
> M CA: Could you check why my e-mail isn't sending?
? _ | listening.request |
* Sure, one moment.
- I sent the letter by express mail.
- My e-mail address has changed.
= Đồng ý.

@f20_p2_17 p=2 d=3 t=office u=TEST
> W UK: Can you cover my shift on Friday?
? _ | listening.request |
* I'm away that day.
- The cover of the book is blue.
- My shift starts at nine on Monday.
= Từ chối gián tiếp.

@f20_p2_18 p=2 d=3 t=marketing u=TEST
> M US: Why don't we put the posters in the lobby?
? _ | listening.suggestion |
* Good idea.
- Because the lobby was painted last week.
- We printed one hundred copies.
= Đồng ý.

@f20_p2_19 p=2 d=3 t=travel u=TEST
> W CA: Let's take a taxi to the station.
? _ | listening.suggestion |
* It's only a short walk.
- The station has a new waiting room.
- I paid the driver twenty dollars.
= Phản đối gián tiếp.

@f20_p2_20 p=2 d=4 t=office u=TEST
> M AU: The coffee machine is out of order again.
? _ | listening.statement |
* I'll call the repair service.
- Coffee or tea, whichever you prefer.
- The order arrived this morning.
= Phản ứng xử lý.

@f20_p2_21 p=2 d=4 t=events u=TEST
> W US: Only twenty people have registered for the workshop.
? _ | listening.statement |
* Let's send another reminder.
- The workshop is on the second floor.
- I registered my car last month.
= Đề xuất xử lý.

@f20_p2_22 p=2 d=4 t=finance u=TEST
> M UK: Didn't the caterer send us a revised quote?
? _ | listening.negative_question |
* Not yet.
- I'd like to quote you on that.
- The caterer is very popular.
= Chưa.

@f20_p2_23 p=2 d=4 t=retail u=TEST
> W AU: Aren't these shoes on sale?
? _ | listening.negative_question |
* The sale ended yesterday.
- They're made of genuine leather.
- I'll sell my old car soon.
= Đợt giảm giá đã hết.

@f20_p2_24 p=2 d=5 t=office u=TEST
> M CA: The new interns start tomorrow, don't they?
? _ | listening.tag_question |
* On Monday, actually.
- They're from the local university.
- I started working here in 2019.
= Thứ Hai.

@f20_p2_25 p=2 d=5 t=travel u=TEST
> W UK: Do you know if the museum allows photography?
? _ | listening.indirect_question |
* Only without flash.
- The museum opened about fifty years ago.
- I took a lot of pictures in Paris.
= Chỉ không dùng đèn flash.

// Part 3 — 13 conversations
@f20_p3_01 p=3 d=2 t=retail u=TEST
> M US: Excuse me, my sister just bought a house with a big backyard, and I want to get her something for gardening.
> W AU: These gloves and tool sets are our best sellers.
> M US: The tool set looks great. Do you offer gift wrapping?
> W AU: Yes, it's free. I'll wrap it for you at the counter.
? What does the man want to buy? | listening.detail |
* A gift
- A plant
- A book
- Some flowers
= Quà cho chị/em gái.
? What does the man ask about? | listening.detail |
* Gift wrapping
- A discount
- Delivery
- Store hours
= Gói quà.
? What will the woman do next? | listening.next_action |
* Wrap an item
- Order a product
- Call a manager
- Show him some gloves
= Gói quà ở quầy.
~ gardening, wrap

@f20_p3_02 p=3 d=2 t=office u=TEST
> W CA: Hi, Alan. Do you know when the new employee handbook will be ready?
> M UK: It's being printed now. We should have copies by Thursday.
> W CA: Great. I'd like to give one to each new hire at Friday's orientation.
> M UK: No problem. I'll bring a box to your office as soon as they arrive.
? What are the speakers discussing? | listening.main_idea |
* An employee handbook
- A job advertisement
- A printing machine
- A training schedule
= Sổ tay nhân viên.
? When will the copies be ready? | listening.detail |
* By Thursday
- Today
- By Friday
- Next week
= Thứ Năm.
? What will the man do? | listening.next_action |
* Deliver some copies
- Lead an orientation
- Write a handbook
- Hire new staff
= Mang hộp sổ tay đến.
~ handbook, new hire

@f20_p3_03 p=3 d=3 t=manufacturing u=TEST
> M AU: Thanks for meeting with me, Paula and Jin. Our customers want our water bottles in more colors.
> W US: We could add pink and orange. Those are popular this year.
> M CA: But we'd need new paint for the production line.
> M AU: Right. Jin, can you find out how much the new paint would cost?
? What do customers want? | listening.detail |
* More color options
- Lower prices
- Larger bottles
- Faster delivery
= Thêm màu.
? What does Jin mention? | listening.detail |
* New paint would be needed.
- The line is too slow.
- Pink is not popular.
- Workers need training.
= Cần sơn mới.
? What is Jin asked to do? | listening.request |
* Check the cost of materials
- Contact customers
- Design a bottle
- Stop the production line
= Hỏi giá sơn.
~ production line, option

@f20_p3_04 p=3 d=3 t=travel u=TEST
> W UK: Hi, I'd like to change my train ticket from Friday to Saturday.
> M US: Let me see. There's a train at ten A.M. on Saturday with seats available.
> W UK: Perfect. Is there a fee to change it?
> M US: Yes, it's five dollars. You can pay by card here.
? What does the woman want to do? | listening.purpose |
* Change a ticket
- Buy a new ticket
- Cancel a trip
- Get a refund
= Đổi vé.
? When will the woman travel? | listening.detail |
* On Saturday
- On Friday
- On Sunday
- Next week
= Thứ Bảy.
? What does the man say about the change? | listening.detail |
* There is a fee.
- It is free.
- It must be done online.
- It is not possible.
= Phí 5 đô.
~ fee, available

@f20_p3_05 p=3 d=3 t=finance u=TEST
> M CA: Hi, I'm calling about my credit card bill. There's a charge from a hotel I've never stayed at.
> W AU: I'm sorry about that. Can you tell me the amount?
> M CA: It's two hundred and forty dollars, from the Grandview Hotel.
> W AU: I'll cancel that charge and send you a new card. It should arrive within a week.
? Why is the man calling? | listening.purpose |
* To report an incorrect charge
- To book a hotel
- To pay a bill
- To increase his credit limit
= Báo khoản phí lạ.
? How much was the charge? | listening.detail |
* $240
- $200
- $140
- $420
= 240 đô.
? What will the woman send the man? | listening.detail |
* A new card
- A refund check
- A hotel voucher
- A statement
= Thẻ mới.
~ charge, statement

@f20_p3_06 p=3 d=4 t=events u=TEST
> W US: Kenji, the band for Saturday's company picnic just canceled.
> M AU: Oh no. Did they say why?
> W US: Their singer is sick. I've called three other bands, but they're all booked.
> M AU: My neighbor plays guitar at weddings.
> W US: Really? Could you ask him if he's free?
? What problem does the woman mention? | listening.problem |
* A band canceled.
- The weather is bad.
- A venue is closed.
- The food is late.
= Ban nhạc hủy.
? What does the man imply when he says, "My neighbor plays guitar at weddings"? | listening.implied_meaning | d=5
* His neighbor might be able to perform.
- He does not like the band.
- He is going to a wedding.
- He wants to learn guitar.
= Gợi ý hàng xóm có thể biểu diễn.
? What does the woman ask the man to do? | listening.request |
* Contact his neighbor
- Call another band
- Cancel the picnic
- Buy a guitar
= Hỏi hàng xóm.
~ picnic, booked

@f20_p3_07 p=3 d=3 t=housing u=TEST
> M UK: Hello, I'm calling about the house painting service on your website.
> W CA: Of course. Are you interested in the inside or the outside of the house?
> M UK: The outside. It's a two-story house.
> W CA: I can send someone to give you a free estimate tomorrow afternoon.
? What service is the man interested in? | listening.main_idea |
* House painting
- House cleaning
- Roof repair
- Window installation
= Sơn nhà.
? What part of the house does the man mention? | listening.detail |
* The outside
- The kitchen
- The basement
- The garage
= Bên ngoài.
? What does the woman offer? | listening.offer |
* A free estimate
- A discount
- Free paint
- A same-day service
= Báo giá miễn phí.
~ estimate, two-story

@f20_p3_08 p=3 d=4 t=technology u=TEST
> W AU: Martin, our online store keeps crashing when customers try to pay.
> M US: When did it start?
> W AU: This morning, after the update.
> M US: Then let's go back to the previous version until we fix the problem. I'll contact the developer.
? What problem is being discussed? | listening.problem |
* A website is not working properly.
- A payment was too high.
- Customers cannot log in.
- A product is out of stock.
= Cửa hàng online bị sập khi thanh toán.
? When did the problem start? | listening.detail |
* After an update
- Last week
- Last night
- After a sale
= Sau bản cập nhật sáng nay.
? What does the man suggest? | listening.suggestion |
* Using an older version
- Closing the store
- Calling customers
- Lowering prices
= Quay lại phiên bản trước.
~ crash, previous version

@f20_p3_09 p=3 d=4 t=office u=TEST
> M CA: Olivia, could you review my proposal before I send it to the client?
> W UK: Sure. When does it need to go out?
> M CA: By the end of the day.
> W UK: I have meetings until four.
> M CA: That's OK. Even half an hour would help.
? What does the man ask the woman to do? | listening.request |
* Review a document
- Attend a meeting
- Call a client
- Write a proposal
= Xem đề xuất.
? Why does the woman say, "I have meetings until four"? | listening.implied_meaning | d=5
* She will not have much time.
- She wants to reschedule her meetings.
- She needs help with her meetings.
- She will leave the office early.
= Ngụ ý không có nhiều thời gian.
? When must the proposal be sent? | listening.detail |
* By the end of the day
- Tomorrow morning
- At four o'clock
- Next week
= Cuối ngày.
~ proposal, review

@f20_p3_10 p=3 d=4 t=health u=TEST
> W US: Thanks for meeting with us, Dr. Lee and Mr. Kowalski. Many patients say it's hard to find our clinic.
> M AU: The sign by the road is quite small.
> M UK: We could put a larger sign up and add directions to our website.
> W US: Great. Mr. Kowalski, please get some prices for a new sign.
? What problem is being discussed? | listening.problem |
* Patients have trouble finding a clinic.
- The waiting time is long.
- The website is broken.
- Doctors are too busy.
= Khó tìm phòng khám.
? According to one of the men, what is the cause? | listening.reason |
* A sign is too small.
- The road is closed.
- The map is wrong.
- The building is old.
= Biển nhỏ.
? What is Mr. Kowalski asked to do? | listening.request |
* Get price quotes
- Update a website
- Call patients
- Repaint a building
= Hỏi giá biển mới.
~ directions, sign

@f20_p3_11 p=3 d=4 t=dining u=TEST
g: Lunch Specials
g| Day | Special
g| Monday | Tomato Soup
g| Tuesday | Chicken Curry
g| Wednesday | Beef Noodles
g| Thursday | Grilled Fish
> M US: I'd like today's special, please.
> W CA: I'm sorry, we ran out of it an hour ago. But tomorrow's special is ready early. Would you like that instead?
> M US: Hmm, I don't eat beef. What else do you recommend?
> W CA: Our vegetable pasta is very popular.
? Look at the graphic. What day is it today? | listening.graphic | d=4
* Tuesday
- Monday
- Wednesday
- Thursday
= Món ngày mai là bò → hôm nay thứ Ba.
? Why does the man decline the woman's first offer? | listening.reason |
* He does not eat beef.
- He is in a hurry.
- It is too expensive.
- He is allergic to fish.
= Không ăn thịt bò.
? What does the woman recommend? | listening.suggestion |
* Vegetable pasta
- Tomato soup
- Grilled fish
- A salad
= Mì rau.
~ special, run out

@f20_p3_12 p=3 d=5 t=office u=TEST
g: Printer Options
g| Model | Pages per minute | Price
g| P100 | 20 | $180
g| P200 | 30 | $260
g| P300 | 40 | $390
g| P400 | 50 | $520
> W AU: We need a new printer for the office. The current one is too slow.
> M UK: How fast does it need to be?
> W AU: At least thirty-five pages per minute. And our budget is four hundred dollars.
> M UK: Then there's only one model that works. I'll order it this afternoon.
? Why does the office need a new printer? | listening.reason |
* The current one is slow.
- The current one is broken.
- The office is growing.
- The old one was stolen.
= Máy cũ chậm.
? Look at the graphic. Which model will the man order? | listening.graphic | d=4
* P300
- P100
- P200
- P400
= ≥35 trang/phút, ≤400 đô → P300.
? When will the man place the order? | listening.detail |
* This afternoon
- Tomorrow
- Next week
- This evening
= Chiều nay.
~ model, budget

@f20_p3_13 p=3 d=5 t=transportation u=TEST
g: Bus Route 7 — Stops
g| Stop | Name
g| 1 | Central Station
g| 2 | City Library
g| 3 | Harbor Park
g| 4 | Medical Center
> M CA: Excuse me, does this bus go to the Medical Center?
> W UK: Yes, but the stop before it is closed today because of road work. So the bus will skip it.
> M CA: That's fine. I'm getting off at the Medical Center.
> W UK: Then you'll be there in about twenty minutes.
? Where does the man want to go? | listening.detail |
* To the Medical Center
- To the library
- To a park
- To a station
= Trung tâm y tế.
? Look at the graphic. Which stop is closed today? | listening.graphic | d=4
* Harbor Park
- Central Station
- City Library
- Medical Center
= Trạm trước Medical Center → Harbor Park.
? How long will the trip take? | listening.detail |
* About twenty minutes
- About ten minutes
- About thirty minutes
- About an hour
= Khoảng 20 phút.
~ skip, road work

// Part 4 — 10 talks
@f20_p4_01 p=4 d=2 t=retail u=TEST
> W US: Attention, shoppers. A child's blue backpack has been found near the toy department. If it belongs to you, please come to the customer service desk on the first floor. Also, don't forget that our café is offering free coffee with any pastry purchase until noon today.
? What has been found? | listening.detail |
* A backpack
- A wallet
- A phone
- A jacket
= Ba lô trẻ em.
? Where should the owner go? | listening.location |
* To the customer service desk
- To the toy department
- To the café
- To the exit
= Quầy dịch vụ khách hàng.
? What is offered until noon? | listening.offer |
* Free coffee with a pastry
- Discounts on toys
- Free parking
- A gift card
= Cà phê miễn phí khi mua bánh.
~ belong, customer service

@f20_p4_02 p=4 d=3 t=travel u=TEST
> M UK: Hi, Ms. Duarte. This is Felix from Horizon Travel. I've found two flight options for your trip to Lima next month. The first is a direct flight, but it's three hundred dollars more expensive. The second has a stop in Miami. Well, you did say the price was your main concern. Please call me back so we can book your tickets.
? Why is the speaker calling? | listening.purpose |
* To discuss flight options
- To confirm a hotel booking
- To cancel a trip
- To request a payment
= Bàn phương án chuyến bay.
? What is mentioned about the direct flight? | listening.detail |
* It costs more.
- It is fully booked.
- It leaves at night.
- It stops in Miami.
= Đắt hơn 300 đô.
? Why does the speaker say, "you did say the price was your main concern"? | listening.implied_meaning | d=5
* To suggest the second option
- To complain about the cost
- To offer a discount
- To ask for more money
= Gợi ý chọn chuyến rẻ hơn.
~ direct flight, concern

@f20_p4_03 p=4 d=3 t=media u=TEST
> W AU: Welcome to Health Matters on Radio Ten. Today, I'm joined by nutritionist Dr. Omar Hassan. Dr. Hassan has worked with professional athletes for fifteen years. He'll explain how simple changes to our breakfast can give us more energy during the day. Later in the show, he'll answer your questions by phone.
? Who is Dr. Hassan? | listening.detail |
* A nutritionist
- An athlete
- A radio host
- A chef
= Chuyên gia dinh dưỡng.
? What will Dr. Hassan talk about? | listening.main_idea |
* Breakfast choices
- Exercise routines
- Sleep problems
- Sports injuries
= Thay đổi bữa sáng.
? How can listeners ask questions? | listening.detail |
* By phone
- By e-mail
- By text message
- In person
= Gọi điện.
~ nutritionist, energy

@f20_p4_04 p=4 d=3 t=events u=TEST
> M US: Good evening, and welcome to the Lakeside Theater. Tonight's performance will begin in five minutes. Please make sure your phones are turned off. There will be one fifteen-minute break, when drinks will be available in the lobby. Photography and video recording are not permitted during the show.
? Where is the announcement being made? | listening.location |
* At a theater
- At a museum
- At an airport
- At a stadium
= Nhà hát.
? How long is the break? | listening.detail |
* Fifteen minutes
- Five minutes
- Ten minutes
- Thirty minutes
= 15 phút.
? What is not permitted? | listening.detail |
* Taking photographs
- Buying drinks
- Leaving the theater
- Sitting in the lobby
= Chụp ảnh, quay phim.
~ performance, permitted

@f20_p4_05 p=4 d=4 t=hr u=TEST
> W CA: Good morning, everyone. As you know, our company is introducing a new health insurance plan next month. It will cover dental care and eye exams, which our old plan didn't. Some of you may have questions about the forms. Don't worry. An insurance representative will be in the main conference room all day Thursday to help you.
? What is the talk mainly about? | listening.main_idea |
* A new insurance plan
- A dental clinic
- A training course
- A company merger
= Gói bảo hiểm mới.
? What does the new plan include? | listening.detail |
* Eye exams
- Gym membership
- Free medicine
- Travel insurance
= Nha khoa và khám mắt.
? Why does the speaker say, "Don't worry"? | listening.implied_meaning | d=5
* Help with the forms will be available.
- The plan will not change.
- The forms are optional.
- The meeting is canceled.
= Có người hỗ trợ.
~ insurance, representative

@f20_p4_06 p=4 d=3 t=travel u=TEST
> M AU: Hello, everyone, and welcome to the City Food Tour. My name is Leo. Over the next three hours, we'll visit five restaurants in the old town and try a local dish at each one. Please let me know now if you have any food allergies. Our first stop is a family-owned bakery just around the corner.
? How long will the tour last? | listening.detail |
* Three hours
- Five hours
- One hour
- All day
= Ba giờ.
? What are listeners asked to do? | listening.request |
* Mention any food allergies
- Pay for their meals
- Bring a map
- Take photos
= Báo dị ứng.
? Where will the group go first? | listening.next_action |
* A bakery
- A museum
- A market
- A café
= Tiệm bánh gia đình.
~ allergy, family-owned

@f20_p4_07 p=4 d=4 t=manufacturing u=TEST
> W UK: Attention, all staff. Starting next Monday, the factory will begin a second shift, from three P.M. to eleven P.M. This is to meet the increased demand for our products. Employees interested in working the evening shift will receive an extra two dollars per hour. Please sign up with your supervisor by Friday.
? What is the announcement about? | listening.main_idea |
* A new work shift
- A factory closure
- A safety inspection
- A new product
= Ca làm thứ hai.
? Why is the change being made? | listening.reason |
* Demand has increased.
- Workers asked for it.
- The factory is moving.
- Machines need repairs.
= Nhu cầu tăng.
? What will evening-shift workers receive? | listening.detail |
* Higher pay
- Free meals
- Extra vacation
- Transportation
= Thêm 2 đô/giờ.
~ shift, demand

@f20_p4_08 p=4 d=4 t=office u=TEST
> M CA: Hi, team. I just got off the phone with Barton Industries. They've decided to sign a three-year contract with us. That's the largest contract in our company's history. I want to thank everyone for all the late nights. Now, we have a lot of work ahead. I'd like to meet with each project leader tomorrow to plan the next steps.
? What is the good news? | listening.main_idea |
* A contract was signed.
- A new office opened.
- Sales doubled.
- A project ended.
= Ký hợp đồng ba năm.
? What does the speaker mean when he says, "Now, we have a lot of work ahead"? | listening.implied_meaning | d=5
* The team must prepare for a busy period.
- The team should take a break.
- The contract might be canceled.
- The work is almost finished.
= Sắp tới sẽ bận.
? What will the speaker do tomorrow? | listening.next_action |
* Meet with project leaders
- Visit Barton Industries
- Hire new staff
- Sign another contract
= Họp với trưởng dự án.
~ contract, project leader

@f20_p4_09 p=4 d=4 t=events u=TEST
g: Workshop Rooms
g| Room | Workshop
g| A | Public Speaking
g| B | Time Management
g| C | Team Building
g| D | Negotiation Skills
> W US: Good morning, and welcome to the Professional Skills Day. Just one change to the program. The heating in Room A isn't working, so the workshop in that room will move to Room D, and Room D's workshop will be held in the main hall instead. Lunch will be served at twelve thirty in the cafeteria.
? Look at the graphic. Which workshop will be held in Room D? | listening.graphic | d=4
* Public Speaking
- Time Management
- Team Building
- Negotiation Skills
= Workshop phòng A chuyển sang D → Public Speaking.
? Why is a change being made? | listening.reason |
* A room's heating is broken.
- A speaker is sick.
- A room is too small.
- A workshop was canceled.
= Hệ thống sưởi hỏng.
? Where will lunch be served? | listening.location |
* In the cafeteria
- In the main hall
- In Room A
- In the lobby
= Nhà ăn.
~ heating, program

@f20_p4_10 p=4 d=5 t=retail u=TEST
g: Sales by Store — May
g| Store | Sales
g| Downtown | $84,000
g| Westfield | $67,000
g| Harbor | $59,000
g| Northgate | $31,000
> M UK: Let's review last month's sales by store. Downtown had the highest sales, as usual. But I'm worried about the store with the lowest numbers. A new shopping mall opened nearby in April, and many customers seem to be going there. I'd like our marketing team to plan a special promotion for that store next month.
? What is the speaker mainly discussing? | listening.main_idea |
* Store sales results
- A new shopping mall
- Staff schedules
- Customer complaints
= Doanh số các cửa hàng.
? Look at the graphic. Which store will have a special promotion? | listening.graphic | d=4
* Northgate
- Downtown
- Westfield
- Harbor
= Thấp nhất → Northgate.
? According to the speaker, why did the store have low sales? | listening.reason |
* A new mall opened nearby.
- The store was closed for repairs.
- Prices were raised.
- Staff were not trained.
= Trung tâm thương mại mới gần đó.
~ promotion, nearby
