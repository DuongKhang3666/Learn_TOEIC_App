// Full test 19 — Listening (Parts 1-4). TEST usage: never shown in practice.
// Part 1 — 6 photographs
@f19_p1_01 p=1 d=1 t=dining u=TEST img=f19_p1_01.jpg
img: Many people in winter coats are sitting at tables outdoors in a sunny square covered with snow. Tall apartment buildings are in the background.
? _ | listening.photo_action |
* Some people are sitting outdoors.
- Some people are shoveling snow.
- Some people are skating on ice.
- Some people are going into a building.
= Mọi người ngồi ngoài trời trên quảng trường phủ tuyết.
~ outdoors, square

@f19_p1_02 p=1 d=2 t=travel u=TEST img=f19_p1_02.jpg
img: Two self-service check-in machines stand side by side in an airport. Their screens show a menu, and airline counters are behind them.
? _ | listening.photo_state | person_absent
* Two machines have been placed next to each other.
- A traveler is printing a boarding pass.
- Some screens are being cleaned.
- A machine is being repaired.
= Hai máy đặt cạnh nhau; không có hành khách.
~ check-in, self-service

@f19_p1_03 p=1 d=2 t=dining u=TEST img=f19_p1_03.jpg
img: A chef in a white jacket is standing in a professional kitchen and looking at a tablet computer. Metal counters, sinks, and hanging pots surround him.
? _ | listening.photo_action | related_object
* A chef is looking at a tablet.
- A chef is stirring a pot.
- A chef is washing some dishes.
- A chef is hanging up some pans.
= Đầu bếp nhìn máy tính bảng, không nấu hay rửa bát.
~ tablet, professional kitchen

@f19_p1_04 p=1 d=3 t=office u=TEST img=f19_p1_04.jpg
img: A slide is projected onto a large screen at the front of a dim meeting room. A table and chairs are on the left. No one can be seen.
? _ | listening.photo_state | person_absent
* An image is being shown on a screen.
- A presenter is pointing at a screen.
- Some chairs are being arranged.
- A screen is being rolled up.
= Hình chiếu lên màn hình; không có người thuyết trình.
~ project, slide

@f19_p1_05 p=1 d=4 t=manufacturing u=TEST img=f19_p1_05.jpg
img: Many wooden pallets have been stacked high on top of one another. The wood is light brown, and nothing is on the pallets.
? _ | listening.photo_state | person_absent
* Some pallets have been stacked up.
- Some boxes are being loaded onto pallets.
- A worker is cutting some wood.
- A forklift is lifting pallets.
= Pallet gỗ chồng lên nhau; không có hàng hay người.
~ pallet, stack

@f19_p1_06 p=1 d=5 t=transportation u=TEST img=f19_p1_06.jpg
img: A wide subway platform with a shiny floor runs between two tracks. Trains are moving past on both sides, and a curved glass roof is at the far end.
? _ | listening.photo_state | wrong_state
* Trains are passing on both sides of a platform.
- Passengers are boarding a train.
- A platform is crowded with travelers.
- A floor is being mopped.
= Tàu chạy hai bên sân ga; sân ga vắng.
~ subway, track

// Part 2 — 25 question-response items
@f19_p2_01 p=2 d=1 t=hr u=TEST
> W US: Who will be interviewing the job candidates tomorrow?
? _ | listening.wh_question | wrong_wh
* Mr. Dawson and I will.
- At ten in the morning.
- About six people applied.
= Hỏi Who.

@f19_p2_02 p=2 d=1 t=retail u=TEST
> M CA: Where are the shopping carts?
? _ | listening.wh_question | wrong_wh
* Right outside the front door.
- I'll pay by card.
- A large cart.
= Hỏi Where.

@f19_p2_03 p=2 d=1 t=office u=TEST
> W AU: When will the new printer be installed?
? _ | listening.wh_question | wrong_wh
* Sometime this afternoon.
- In the copy room.
- It prints in color.
= Hỏi When.

@f19_p2_04 p=2 d=1 t=dining u=TEST
> M UK: What kind of dessert would you like?
? _ | listening.wh_question | wrong_wh
* I'll have the apple pie.
- It's very kind of you.
- After dinner.
= Hỏi What kind.

@f19_p2_05 p=2 d=2 t=transportation u=TEST
> W CA: Why is the highway so crowded this morning?
? _ | listening.wh_question | wrong_wh
* There's construction near exit twelve.
- About forty minutes.
- I drive a small car.
= Hỏi Why.

@f19_p2_06 p=2 d=2 t=events u=TEST
> M US: How many people have signed up for the workshop?
? _ | listening.wh_question | wrong_wh
* Twenty-five so far.
- On the second floor.
- Sign here, please.
= Hỏi How many. "sign" bẫy lặp.

@f19_p2_07 p=2 d=2 t=finance u=TEST
> W UK: Which credit card do you want to use?
? _ | listening.wh_question |
* The one ending in four-four-two.
- About two hundred dollars.
- I'd like a receipt.
= Hỏi Which.

@f19_p2_08 p=2 d=2 t=travel u=TEST
> M AU: How far is the hotel from the convention center?
? _ | listening.wh_question | wrong_wh
* It's a five-minute walk.
- Three nights.
- It's far too expensive.
= Hỏi How far.

@f19_p2_09 p=2 d=2 t=technology u=TEST
> W US: What's wrong with the scanner?
? _ | listening.wh_question |
* The cover won't close properly.
- Scan both pages.
- It's a new model.
= Hỏi What's wrong.

@f19_p2_10 p=2 d=3 t=marketing u=TEST
> M CA: Whose idea was the new slogan?
? _ | listening.wh_question | wrong_wh
* Anita came up with it.
- It's very catchy.
- On the new poster.
= Hỏi Whose idea.

@f19_p2_11 p=2 d=2 t=office u=TEST
> W AU: Are you coming to the staff meeting at three?
? _ | listening.yes_no |
* Yes, I'll be there.
- It's a long meeting.
- I met her yesterday.
= Có.

@f19_p2_12 p=2 d=2 t=shipping u=TEST
> M UK: Has the shipment from Korea arrived yet?
? _ | listening.yes_no |
* It's held up at customs.
- I've been to Korea.
- It's a large ship.
= Chưa, kẹt hải quan.

@f19_p2_13 p=2 d=3 t=housing u=TEST
> W CA: Is the storage unit in the basement included in the rent?
? _ | listening.yes_no |
* There's a small monthly fee for it.
- I stored it in the closet.
- The rent is due on the first.
= Không, có phí riêng.

@f19_p2_14 p=2 d=3 t=events u=TEST
> M US: Would you rather have the party indoors or outside?
? _ | listening.choice |
* Let's check the weather forecast first.
- Yes, I'd like that.
- It was a great party.
= Gián tiếp: xem thời tiết.

@f19_p2_15 p=2 d=3 t=retail u=TEST
> W UK: Will you pay with cash or a credit card?
? _ | listening.choice |
* Cash, please.
- Yes, I will.
- It's on sale.
= Chọn tiền mặt.

@f19_p2_16 p=2 d=3 t=office u=TEST
> M AU: Could you show me how to use the new phone system?
? _ | listening.request |
* Sure, I have a few minutes now.
- It's a new phone.
- The system was expensive.
= Đồng ý.

@f19_p2_17 p=2 d=3 t=travel u=TEST
> W US: Can you recommend a good restaurant near here?
? _ | listening.request |
* The Italian place on the corner is excellent.
- I'd recommend him for the job.
- Near the window.
= Gợi ý nhà hàng.

@f19_p2_18 p=2 d=3 t=hr u=TEST
> M CA: Why don't we let new hires shadow a senior colleague for their first week?
? _ | listening.suggestion |
* That would help them learn faster.
- Because they were hired in May.
- It's sunny outside.
= Đồng ý. "shadow/sunny" bẫy liên tưởng.

@f19_p2_19 p=2 d=3 t=dining u=TEST
> W AU: How about ordering lunch from the new Thai restaurant?
? _ | listening.suggestion |
* I had Thai food yesterday.
- It's a new restaurant.
- At noon.
= Từ chối gián tiếp.

@f19_p2_20 p=2 d=4 t=technology u=TEST
> M UK: The website has been down since this morning.
? _ | listening.statement |
* The IT team is already working on it.
- I'll go downstairs.
- It's a nice website.
= Đang xử lý.

@f19_p2_21 p=2 d=4 t=retail u=TEST
> W CA: We've sold out of the blue sweaters.
? _ | listening.statement |
* Let's order more from the supplier.
- I'd like a red one.
- They sold the car.
= Phản ứng xử lý.

@f19_p2_22 p=2 d=4 t=office u=TEST
> M US: Shouldn't we confirm the meeting time with the client?
? _ | listening.negative_question |
* I sent her an e-mail this morning.
- The client is very busy.
- It's a short meeting.
= Đã xác nhận.

@f19_p2_23 p=2 d=4 t=finance u=TEST
> W UK: Isn't the tax deadline next week?
? _ | listening.negative_question |
* No, it's at the end of the month.
- The tax rate went up.
- I'll take a week off.
= Không, cuối tháng.

@f19_p2_24 p=2 d=5 t=events u=TEST
> M AU: You're giving a speech at the conference, aren't you?
? _ | listening.tag_question |
* Only a short one on Friday.
- The conference was great.
- I gave it to him.
= Có, bài ngắn.

@f19_p2_25 p=2 d=5 t=office u=TEST
> W US: Do you know who left these files in the meeting room?
? _ | listening.indirect_question |
* They belong to the accounting team.
- Leave them on my desk.
- The room is booked.
= Của phòng kế toán.

// Part 3 — 13 conversations
@f19_p3_01 p=3 d=2 t=travel u=TEST
> W CA: Hi, I'd like to check in for my flight to Vancouver.
> M US: Certainly. May I see your passport? And are you checking any bags?
> W CA: Just this one suitcase.
> M US: All right. Your flight leaves from gate twenty-two, and boarding begins at ten fifteen.
? Where most likely are the speakers? | listening.location |
* At an airport
- At a train station
- At a hotel
- At a bus terminal
= Sân bay.
? What does the man ask to see? | listening.request |
* A passport
- A ticket
- A credit card
- A hotel booking
= Hộ chiếu.
? When does boarding begin? | listening.detail |
* At 10:15
- At 10:50
- At 10:00
- At 12:20
= 10 giờ 15.
~ check in, boarding

@f19_p3_02 p=3 d=2 t=office u=TEST
> M UK: Sarah, do you know where the extra chairs are? We need more for the training session.
> W AU: They're in the storage room on the fifth floor.
> M UK: Do I need a key?
> W AU: Yes. You can get one from the security desk in the lobby.
? What does the man need? | listening.detail |
* Extra chairs
- A projector
- A meeting room
- Training materials
= Ghế thêm.
? Where are the items? | listening.location |
* In a storage room
- In the lobby
- In a training room
- In an office
= Phòng kho tầng 5.
? Where can the man get a key? | listening.detail |
* From security
- From the woman
- From a manager
- From reception
= Bàn bảo vệ.
~ storage room, security desk

@f19_p3_03 p=3 d=3 t=marketing u=TEST
> M CA: Hi, Lena, hi, Greg. Our client wants a new logo for their coffee shops.
> W UK: Do they have any ideas about colors?
> M US: They mentioned brown and green, to look natural.
> M CA: Right. Lena, can you sketch a few designs by Wednesday?
? What does the client want? | listening.detail |
* A new logo
- A website
- A store design
- A menu
= Logo mới.
? What colors did the client mention? | listening.detail |
* Brown and green
- Red and yellow
- Blue and white
- Black and gold
= Nâu và xanh lá.
? What is Lena asked to do? | listening.request |
* Draw some designs
- Meet the client
- Visit a coffee shop
- Write a proposal
= Phác thảo thiết kế.
~ sketch, natural

@f19_p3_04 p=3 d=3 t=health u=TEST
> W US: Hi, Mr. Brandt? It's Joanna at Lakeshore Physical Therapy. Just a quick call about your first session with us tomorrow at nine.
> M AU: Oh, good. Is there anything I should bring along?
> W US: Please bring your insurance card and a list of any medicines you're taking.
> M AU: OK. And can I park in the building?
> W US: Yes, the garage is free for patients.
? Why is the woman calling? | listening.purpose |
* To remind the man of a session
- To change an appointment
- To ask for a payment
- To give test results
= Nhắc lịch hẹn.
? What should the man bring? | listening.detail |
* An insurance card
- A doctor's note
- Medical images
- A parking ticket
= Thẻ bảo hiểm và danh sách thuốc.
? What does the woman say about parking? | listening.detail |
* It is free.
- It is limited.
- It is on the street.
- It costs five dollars.
= Miễn phí cho bệnh nhân.
~ insurance, garage

@f19_p3_05 p=3 d=3 t=retail u=TEST
> M UK: Excuse me, I bought this lamp here last week, but it doesn't turn on.
> W CA: I'm sorry. Did you try a different light bulb?
> M UK: Yes, I tried two.
> W CA: Then I'll exchange it for a new one. Let me get one from the back.
? What problem does the man have? | listening.problem |
* A lamp does not work.
- A light bulb is too bright.
- A lamp is the wrong color.
- A receipt is lost.
= Đèn không sáng.
? What does the woman ask about? | listening.detail |
* Whether he tried another bulb
- Whether he has a receipt
- When he bought the item
- How much he paid
= Đã thử bóng khác chưa.
? What will the woman do next? | listening.next_action |
* Get a replacement
- Give a refund
- Call a manager
- Repair the lamp
= Lấy đèn mới.
~ exchange, bulb

@f19_p3_06 p=3 d=4 t=manufacturing u=TEST
> W AU: Henry, the order for Pacific Tools needs to ship on Friday, but we're short on packing materials.
> M US: How short?
> W AU: We only have enough boxes for about half the order.
> M US: The supply store across town sells boxes.
> W AU: Great. I'll drive there after lunch.
? What problem does the woman mention? | listening.problem |
* There are not enough boxes.
- An order was canceled.
- A delivery truck is late.
- Some tools are damaged.
= Thiếu thùng.
? What does the man imply when he says, "The supply store across town sells boxes"? | listening.implied_meaning | d=5
* The woman can buy more there.
- The store is too far away.
- The prices are too high.
- The store is closed today.
= Gợi ý mua ở đó.
? What will the woman do after lunch? | listening.next_action |
* Go to a store
- Call the client
- Pack the order
- Meet a supplier
= Lái xe đến cửa hàng.
~ packing materials, ship

@f19_p3_07 p=3 d=3 t=events u=TEST
> M CA: Hi, I'm calling about the art class for beginners on Tuesday evenings.
> W US: Yes, it starts next week and runs for eight weeks.
> M CA: Do I need to buy my own supplies?
> W US: No, paints and brushes are included in the fee. Just bring an old shirt.
? What is the man interested in? | listening.main_idea |
* An art class
- A music lesson
- A cooking course
- A painting job
= Lớp vẽ.
? How long does the course last? | listening.detail |
* Eight weeks
- Two weeks
- Four weeks
- One month
= Tám tuần.
? What should the man bring? | listening.detail |
* An old shirt
- Paints
- Brushes
- A sketchbook
= Áo cũ.
~ supplies, beginner

@f19_p3_08 p=3 d=4 t=technology u=TEST
> W UK: Carl, the customer database has been very slow lately.
> M AU: I know. It's because we've added so many new records.
> W UK: Can we fix it?
> M AU: We could move it to a larger server. I'll ask the IT manager for approval today.
? What problem is being discussed? | listening.problem |
* A database is slow.
- A server was stolen.
- Some records were lost.
- A customer complained.
= Cơ sở dữ liệu chậm.
? What caused the problem? | listening.reason |
* More data was added.
- A virus infected it.
- Old computers were used.
- An update failed.
= Thêm nhiều bản ghi.
? What will the man do today? | listening.next_action |
* Request approval
- Buy a server
- Delete some records
- Call the customers
= Xin phê duyệt.
~ database, server

@f19_p3_09 p=3 d=4 t=hr u=TEST
> M US: Maria, I'm thinking about applying for the manager position in the Chicago office.
> W CA: That's exciting. But you just bought a house here.
> M US: I know. But it's a big opportunity.
> W CA: Well, why don't you talk to Ms. Tanaka? She moved from Chicago last year.
? What is the man considering? | listening.main_idea |
* Applying for a new job
- Buying a house
- Retiring early
- Opening an office
= Ứng tuyển vị trí quản lý.
? Why does the woman say, "But you just bought a house here"? | listening.implied_meaning | d=5
* She thinks moving might be difficult for him.
- She wants to visit his house.
- She is interested in buying it.
- She thinks the house is too expensive.
= Ngụ ý chuyển đi sẽ khó.
? What does the woman suggest? | listening.suggestion |
* Speaking with a colleague
- Selling the house
- Visiting Chicago
- Asking for a raise
= Nói chuyện với bà Tanaka.
~ opportunity, position

@f19_p3_10 p=3 d=4 t=dining u=TEST
> W AU: Thanks for coming, Raúl and Ben. Our customers want more healthy options on the menu.
> M CA: We could add a few salads and grilled fish dishes.
> M UK: And maybe smaller portions for lunch.
> W AU: Good ideas. Raúl, please create some sample dishes, and we'll taste them on Monday.
? What is the conversation mainly about? | listening.main_idea |
* Changing a menu
- Hiring cooks
- Lowering prices
- Opening a new restaurant
= Thực đơn lành mạnh hơn.
? What does one of the men suggest? | listening.suggestion |
* Offering smaller portions
- Closing at lunch
- Raising prices
- Adding desserts
= Phần nhỏ hơn cho bữa trưa.
? What will happen on Monday? | listening.next_action |
* Some dishes will be tasted.
- A new menu will be printed.
- The restaurant will reopen.
- Customers will be surveyed.
= Nếm thử món.
~ portion, healthy option

@f19_p3_11 p=3 d=4 t=transportation u=TEST
g: Parking Rates — City Center Garage
g| Time | Price
g| Up to 1 hour | $4
g| 1–3 hours | $9
g| 3–6 hours | $15
g| Full day | $22
> M US: Excuse me, how much does it cost to park here?
> W UK: It depends on how long you stay. How long will you be?
> M US: I have a meeting that will last about two hours, and then lunch with a client.
> W UK: Then you'll probably be here about four hours. You pay when you leave.
? Why is the man in the city center? | listening.purpose |
* For business meetings
- To go shopping
- To visit a museum
- To see a doctor
= Họp và ăn trưa với khách.
? Look at the graphic. How much will the man most likely pay? | listening.graphic | d=4
* $15
- $4
- $9
- $22
= Khoảng 4 giờ → 3–6 giờ, 15 đô.
? When does the man need to pay? | listening.detail |
* When he leaves
- Before he parks
- At the meeting
- Online
= Trả khi ra.
~ garage, depend

@f19_p3_12 p=3 d=5 t=retail u=TEST
g: Store Floor Directory
g| Floor | Department
g| 1 | Cosmetics
g| 2 | Women's Clothing
g| 3 | Men's Clothing
g| 4 | Home Goods
> W CA: Hi, I'm looking for a gift for my brother. Maybe a wallet or a belt.
> M AU: Men's accessories are on the floor with men's clothing.
> W CA: Thanks. Is there an elevator?
> M AU: Yes, behind the cosmetics counter. And we offer free gift wrapping at every register.
? What does the woman want to buy? | listening.detail |
* A gift for her brother
- A dress for herself
- Home decorations
- Cosmetics
= Quà cho anh/em trai.
? Look at the graphic. Which floor will the woman go to? | listening.graphic | d=4
* Floor 3
- Floor 1
- Floor 2
- Floor 4
= Đồ nam → tầng 3.
? What does the man say is free? | listening.detail |
* Gift wrapping
- Delivery
- Alterations
- Parking
= Gói quà miễn phí.
~ accessories, register

@f19_p3_13 p=3 d=5 t=events u=TEST
g: Concert Seating
g| Section | Price
g| Floor | $120
g| Lower Balcony | $85
g| Upper Balcony | $50
g| Standing Area | $40
> M UK: Hi, I'd like two tickets for Saturday's concert, please.
> W US: Sure. Where would you like to sit?
> M UK: We'd like to sit down, but our budget is about one hundred dollars for both tickets.
> W US: Then the cheapest seats would be best for you. I'll print them now.
? What does the man want to buy? | listening.detail |
* Concert tickets
- A music album
- A gift card
- A parking pass
= Vé hòa nhạc.
? Look at the graphic. Which section will the man most likely choose? | listening.graphic | d=4
* Upper Balcony
- Floor
- Lower Balcony
- Standing Area
= Muốn ngồi, 2 vé ≤ 100 đô → Upper Balcony 50 đô.
? What will the woman do next? | listening.next_action |
* Print the tickets
- Call a manager
- Check the seating chart online
- Give a discount
= In vé.
~ section, balcony

// Part 4 — 10 talks
@f19_p4_01 p=4 d=2 t=travel u=TEST
> W AU: Good morning, passengers. Welcome aboard the Coastal Express. This train will stop at Bayside, Port Hill, and Seaview before arriving in Riverton at eleven forty-five. Our café car is located in the middle of the train and serves hot drinks and sandwiches. Please keep your bags out of the aisles.
? Where is the announcement being made? | listening.location |
* On a train
- On a plane
- On a bus
- On a boat
= Trên tàu hỏa.
? When will the train arrive in Riverton? | listening.detail |
* At 11:45
- At 11:15
- At 10:45
- At 12:45
= 11 giờ 45.
? What are passengers asked to do? | listening.request |
* Keep the aisles clear
- Show their tickets
- Turn off their phones
- Stay seated
= Không để túi ở lối đi.
~ aisle, café car

@f19_p4_02 p=4 d=3 t=office u=TEST
> M US: Hi, Angela, this is Doug from facilities. You asked about getting a standing desk for your office. We have one in stock, and I can set it up on Thursday. The only thing is, I'll need to move your bookshelf. It's quite heavy. Could you take the books off before then? Let me know if Thursday works for you.
? What is the speaker calling about? | listening.purpose |
* Setting up a desk
- Ordering books
- Moving offices
- Repairing a bookshelf
= Lắp bàn đứng.
? Why does the speaker say, "It's quite heavy"? | listening.implied_meaning | d=5
* To explain why the books should be removed
- To complain about his work
- To ask for help from the woman
- To suggest buying a new bookshelf
= Giải thích lý do cần lấy sách ra.
? When will the speaker do the work? | listening.detail |
* On Thursday
- Today
- On Monday
- Next week
= Thứ Năm.
~ standing desk, in stock

@f19_p4_03 p=4 d=3 t=media u=TEST
> W CA: Good evening, and welcome to Business Tonight. My guest is Jacob Stone, the founder of Greenleaf, a company that makes furniture from recycled materials. Last year, Greenleaf's sales doubled, and it now exports to twelve countries. Jacob will tell us how he started the business and what's next for the company.
? Who is Jacob Stone? | listening.detail |
* A company founder
- A furniture designer
- A news reporter
- A recycling worker
= Người sáng lập.
? What does Greenleaf make? | listening.detail |
* Furniture
- Clothing
- Paper
- Toys
= Đồ nội thất từ vật liệu tái chế.
? What is mentioned about Greenleaf? | listening.detail |
* Its sales doubled.
- It opened a store.
- It hired twelve people.
- It won an award.
= Doanh số tăng gấp đôi.
~ founder, export

@f19_p4_04 p=4 d=3 t=events u=TEST
> M UK: Welcome to the Oakdale Science Museum. Today, we have a special exhibit about space travel on the second floor. At two P.M., there will be a short film in our theater. Please note that food and drinks are not allowed in the exhibit halls. Our café on the first floor is open until four.
? Where is the talk taking place? | listening.location |
* At a museum
- At a school
- At a movie theater
- At a library
= Bảo tàng.
? What will happen at 2 P.M.? | listening.detail |
* A film will be shown.
- A tour will begin.
- The café will close.
- A speaker will arrive.
= Chiếu phim.
? What is not allowed in the exhibit halls? | listening.detail |
* Food and drinks
- Photography
- Children
- Bags
= Đồ ăn uống.
~ exhibit, theater

@f19_p4_05 p=4 d=4 t=retail u=TEST
> W US: Good morning, team. Before the store opens, I have some news. Starting today, customers can order online and pick up their items here at the store. Their orders will be ready in the back room. I know we're already busy in the mornings. That's why we're hiring two new part-time workers next week to help.
? What new service is being introduced? | listening.main_idea |
* Picking up online orders at the store
- Home delivery
- A membership card
- Longer store hours
= Đặt online, nhận tại cửa hàng.
? Where will orders be kept? | listening.detail |
* In the back room
- At the front counter
- In the parking lot
- In lockers
= Phòng sau.
? Why does the speaker say, "I know we're already busy in the mornings"? | listening.implied_meaning | d=5
* To acknowledge a concern before giving a solution
- To ask staff to work faster
- To complain about the schedule
- To change the opening time
= Thừa nhận lo ngại rồi đưa giải pháp.
~ pick up, part-time

@f19_p4_06 p=4 d=3 t=health u=TEST
> M AU: Welcome to today's yoga class. My name is Peter. If this is your first time, please let me know so I can help you with the positions. We'll start with some breathing exercises, then move on to stretching. Please turn off your phones. Water is available near the door.
? Who is the speaker? | listening.speaker |
* A yoga instructor
- A doctor
- A gym owner
- A nurse
= Giáo viên yoga.
? What will the class start with? | listening.detail |
* Breathing exercises
- Stretching
- Running
- A video
= Bài tập thở.
? What are listeners asked to do? | listening.request |
* Turn off their phones
- Bring water
- Pay at the door
- Sign a form
= Tắt điện thoại.
~ breathing, stretch

@f19_p4_07 p=4 d=4 t=finance u=TEST
> W UK: Good afternoon, investors. I'm pleased to report that our company had a very successful year. Revenue rose by eighteen percent, mainly because of strong sales in Asia. We also opened two new offices, in Seoul and Jakarta. Next year, we plan to launch a new line of products for small businesses. I'll now answer your questions.
? Who most likely are the listeners? | listening.listener |
* Investors
- New employees
- Customers
- Reporters
= Nhà đầu tư.
? What caused the revenue increase? | listening.reason |
* Strong sales in Asia
- Lower costs
- A new product
- A company merger
= Bán mạnh ở châu Á.
? What does the company plan to do next year? | listening.detail |
* Launch new products
- Open an office in Europe
- Hire a new CEO
- Close a factory
= Ra dòng sản phẩm mới.
~ revenue, investor

@f19_p4_08 p=4 d=4 t=office u=TEST
> M CA: Hello, everyone. Our department has been asked to reduce paper use by thirty percent this year. From now on, please print only when necessary, and use double-sided printing. Meeting agendas will be shared on screen instead of on paper. I realize this is a big change. But last year we used more paper than any other department.
? What is the main topic of the talk? | listening.main_idea |
* Reducing paper use
- Buying new printers
- Holding fewer meetings
- Changing departments
= Giảm dùng giấy.
? How will meeting agendas be shared? | listening.detail |
* On a screen
- By mail
- On paper
- By phone
= Trên màn hình.
? Why does the speaker say, "But last year we used more paper than any other department"? | listening.implied_meaning | d=5
* To show why the change is needed
- To praise the department
- To ask for a larger budget
- To complain about other departments
= Giải thích vì sao cần thay đổi.
~ double-sided, agenda

@f19_p4_09 p=4 d=4 t=travel u=TEST
g: Tour Schedule
g| Day | Activity
g| Monday | City Walking Tour
g| Tuesday | Wine Country Trip
g| Wednesday | Mountain Hike
g| Thursday | Boat Cruise
> W AU: Good evening, everyone. I hope you enjoyed today's walking tour. I have an important update. Because heavy rain is expected on Wednesday, we'll switch that day's activity with the boat cruise. The weather is supposed to be clear later in the week. Please wear comfortable shoes and bring a raincoat just in case.
? What day is it today? | listening.inference |
* Monday
- Tuesday
- Wednesday
- Thursday
= Hôm nay đi bộ trong phố → thứ Hai.
? Look at the graphic. What will the group do on Wednesday? | listening.graphic | d=4
* Go on a boat cruise
- Take a walking tour
- Visit wine country
- Hike in the mountains
= Đổi chỗ với chuyến du thuyền.
? What are listeners advised to bring? | listening.request |
* A raincoat
- A camera
- Sunglasses
- Snacks
= Áo mưa.
~ switch, cruise

@f19_p4_10 p=4 d=5 t=hr u=TEST
g: Employee Survey — Most Requested Benefits
g| Benefit | Votes
g| Flexible hours | 142
g| Gym membership | 98
g| Free lunch | 75
g| Extra vacation day | 61
> M US: Thank you all for completing the employee survey. As you can see, flexible hours were the most popular request. Unfortunately, that's not possible yet because of our customer service schedule. However, management has agreed to provide the second most requested benefit, starting next month. Details will be sent by e-mail.
? What is the speaker discussing? | listening.main_idea |
* The results of a survey
- A new customer service policy
- A company merger
- Vacation schedules
= Kết quả khảo sát.
? Why can't the company offer flexible hours? | listening.reason |
* Because of customer service needs
- Because of the cost
- Because employees disagree
- Because of new laws
= Lịch chăm sóc khách hàng.
? Look at the graphic. Which benefit will be provided? | listening.graphic | d=4
* Gym membership
- Flexible hours
- Free lunch
- Extra vacation day
= Thứ hai → phòng gym.
~ benefit, survey
