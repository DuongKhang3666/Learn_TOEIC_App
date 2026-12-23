// Full test 12 — Listening (Parts 1-4). TEST usage: never shown in practice.
// Part 1 — 6 photographs
@f12_p1_01 p=1 d=1 t=travel u=TEST img=f12_p1_01.jpg
img: Several people are sitting on tall stools at a counter in front of large windows. They are looking out at a city with a large domed building.
? _ | listening.photo_action |
* Some people are seated by a window.
- Some people are cleaning a window.
- Some people are walking across a bridge.
- Some people are setting up stools.
= Mọi người ngồi trên ghế cao cạnh cửa kính nhìn ra thành phố.
~ stool, seated

@f12_p1_02 p=1 d=2 t=events u=TEST img=f12_p1_02.jpg
img: A man is standing and holding a microphone and a phone. A woman stands behind a table with a laptop and a speaker on it. Bookshelves are in the background.
? _ | listening.photo_action |
* A man is holding a microphone.
- A woman is putting books on a shelf.
- A man is sitting at a laptop.
- Some people are moving a table.
= Người đàn ông cầm micro. Người phụ nữ đứng, không xếp sách.
~ microphone, bookshelf

@f12_p1_03 p=1 d=2 t=events u=TEST img=f12_p1_03.jpg
img: A large group of people wearing colorful clothes is standing together in two rows and posing for a photograph. A banner stands on the right.
? _ | listening.photo_action |
* A group of people is posing for a picture.
- Some people are sitting in a circle.
- Some people are hanging a banner.
- A crowd is leaving a building.
= Một nhóm người đứng tạo dáng chụp ảnh.
~ pose, banner

@f12_p1_04 p=1 d=3 t=manufacturing u=TEST img=f12_p1_04.jpg
img: A worker in an orange safety vest and a cap is reaching up to work on a metal box attached to a white wall.
? _ | listening.photo_action | related_object
* A worker is working on some equipment.
- A worker is painting a wall.
- A worker is taking off his vest.
- A worker is climbing a ladder.
= Công nhân đang thao tác trên hộp thiết bị gắn tường. Không sơn tường, không leo thang.
~ safety vest, equipment

@f12_p1_05 p=1 d=3 t=general u=TEST img=f12_p1_05.jpg
img: Two yellow wooden lawn chairs stand side by side on a green lawn. Bushes are behind them. No one is sitting in them.
? _ | listening.photo_state | person_absent
* Two chairs have been placed on the grass.
- Some chairs are being painted yellow.
- Some people are relaxing in the garden.
- The grass is being cut.
= Không có người. Hai ghế đặt trên bãi cỏ.
~ lawn chair, lawn

@f12_p1_06 p=1 d=4 t=events u=TEST img=f12_p1_06.jpg
img: Many white folding chairs have been arranged in rows inside a large hall. Numbered signs are attached to some chairs. A few people are walking in the background.
? _ | listening.photo_state | wrong_state
* Rows of chairs have been set up in a hall.
- Some chairs are stacked against a wall.
- An audience is listening to a speaker.
- Workers are folding up the chairs.
= Ghế xếp thành hàng; không chồng, chưa có khán giả.
~ folding chair, arrange

// Part 2 — 25 question-response items
@f12_p2_01 p=2 d=1 t=office u=TEST
> M AU: Who left this umbrella in the meeting room?
? _ | listening.wh_question | wrong_wh
* I think it's Mr. Hamid's.
- Yes, it's raining hard.
- In the corner by the door.
= Hỏi Who → của ông Hamid.

@f12_p2_02 p=2 d=1 t=transportation u=TEST
> W US: How far is the nearest subway station?
? _ | listening.wh_question | wrong_wh
* Just a five-minute walk.
- Every ten minutes.
- A monthly pass.
= Hỏi How far → khoảng cách.

@f12_p2_03 p=2 d=1 t=retail u=TEST
> M UK: What time does the pharmacy close tonight?
? _ | listening.wh_question | wrong_wh
* Not until ten.
- On the corner of Fifth Street.
- Some cold medicine.
= Hỏi What time.

@f12_p2_04 p=2 d=1 t=hr u=TEST
> W CA: Are you coming to the orientation for new hires?
? _ | listening.yes_no |
* Yes, I'm giving the welcome speech.
- She was hired last month.
- An orientation packet.
= Có, tôi phát biểu chào mừng.

@f12_p2_05 p=2 d=2 t=events u=TEST
> M US: Where will the awards ceremony be held this year?
? _ | listening.wh_question | wrong_wh
* At the Grandview Hotel.
- Next Friday evening.
- Ms. Lee won it last year.
= Hỏi Where.

@f12_p2_06 p=2 d=2 t=finance u=TEST
> W AU: Why was the invoice sent back?
? _ | listening.wh_question |
* The amount was wrong.
- I'll send it by e-mail.
- On the back of the page.
= Hỏi Why → số tiền sai.

@f12_p2_07 p=2 d=2 t=technology u=TEST
> M CA: Should I save the file to the shared drive or to my computer?
? _ | listening.choice |
* The shared drive, so we can all see it.
- Yes, please save it.
- It's a large file.
= Câu hỏi lựa chọn → chọn ổ dùng chung.

@f12_p2_08 p=2 d=2 t=dining u=TEST
> W UK: Could you recommend a good place for lunch nearby?
? _ | listening.request |
* There's a great noodle shop across the street.
- I had lunch at noon.
- Yes, it's a good recommendation.
= Nhờ gợi ý → chỉ quán mì.

@f12_p2_09 p=2 d=2 t=shipping u=TEST
> M AU: When should the boxes be picked up?
? _ | listening.wh_question | wrong_wh
* Any time after three.
- At the loading dock.
- Twelve boxes.
= Hỏi When.

@f12_p2_10 p=2 d=2 t=housing u=TEST
> W US: Is there a laundry room in the building?
? _ | listening.yes_no |
* There's one in the basement.
- I washed it yesterday.
- The room has a nice view.
= Có, dưới tầng hầm.

@f12_p2_11 p=2 d=3 t=management u=TEST
> M UK: Why hasn't the new policy been announced yet?
? _ | listening.wh_question |
* The directors are still reviewing it.
- It was a nice announcement.
- The policy number is on the form.
= Lý do: giám đốc vẫn đang xem xét.

@f12_p2_12 p=2 d=3 t=travel u=TEST
> W CA: You've stayed at the Marlow Inn before, haven't you?
? _ | listening.tag_question |
* Only once, a few years ago.
- I'll stay a bit longer.
- It's on Marlow Avenue.
= Câu hỏi đuôi → chỉ một lần.

@f12_p2_13 p=2 d=3 t=office u=TEST
> M US: The supply closet is out of printer paper.
? _ | listening.statement |
* I'll put in an order this afternoon.
- The printer is on the second floor.
- Yes, the closet is closed.
= Trần thuật → đề xuất đặt hàng.

@f12_p2_14 p=2 d=3 t=marketing u=TEST
> W AU: How about running the ad in the Sunday paper?
? _ | listening.suggestion |
* That would reach a lot of readers.
- I ran three miles on Sunday.
- The paper is on your desk.
= Đề xuất → đồng ý, đưa lý do. B bẫy ran.

@f12_p2_15 p=2 d=3 t=retail u=TEST
> M CA: Do you have this sweater in a larger size?
? _ | listening.yes_no |
* Let me check in the back.
- It's a bit expensive.
- I wear a medium.
= Trả lời gián tiếp: để tôi kiểm tra kho.

@f12_p2_16 p=2 d=3 t=hr u=TEST
> W UK: Which candidate did the committee choose?
? _ | listening.wh_question |
* They haven't announced it yet.
- A committee of five people.
- I'd choose the blue one.
= Chưa công bố.

@f12_p2_17 p=2 d=3 t=events u=TEST
> M US: Wasn't the concert supposed to start at eight?
? _ | listening.negative_question |
* The band is running a little late.
- I bought two tickets.
- It was a great start.
= Câu hỏi phủ định → ban nhạc đến trễ.

@f12_p2_18 p=2 d=4 t=finance u=TEST
> W CA: Who approves expense reports over five hundred dollars?
? _ | listening.wh_question |
* That depends on the department.
- About five hundred.
- I'll report it tomorrow.
= Trả lời gián tiếp: tùy phòng ban.

@f12_p2_19 p=2 d=4 t=office u=TEST
> M AU: Would you rather meet in person or by video call?
? _ | listening.choice |
* Whatever is easier for you.
- Yes, I'd like that.
- The call lasted an hour.
= Câu hỏi lựa chọn → sao cũng được.

@f12_p2_20 p=2 d=4 t=manufacturing u=TEST
> W US: The new assembly line should be running by next week.
? _ | listening.statement |
* That's earlier than we expected.
- A long line at the store.
- I assembled it myself.
= Trần thuật → phản hồi.

@f12_p2_21 p=2 d=4 t=travel u=TEST
> M UK: Can you book me a window seat on the flight to Madrid?
? _ | listening.request |
* Only aisle seats are left, I'm afraid.
- The window is open.
- I've been to Madrid twice.
= Không còn ghế cửa sổ.

@f12_p2_22 p=2 d=4 t=technology u=TEST
> W AU: How often do we back up the customer database?
? _ | listening.wh_question |
* Every night at midnight.
- About a thousand customers.
- Please back up the truck.
= Hỏi How often.

@f12_p2_23 p=2 d=4 t=dining u=TEST
> M CA: I'd like to change my reservation to Saturday.
? _ | listening.statement |
* What time works for you?
- The reservation is under Kim.
- It changed last year.
= Trần thuật → hỏi giờ phù hợp.

@f12_p2_24 p=2 d=5 t=management u=TEST
> W UK: Didn't Ms. Novak want to see the sales figures before the meeting?
? _ | listening.negative_question |
* I e-mailed them to her this morning.
- The meeting room is on the left.
- Sales went up last month.
= Đã gửi e-mail sáng nay.

@f12_p2_25 p=2 d=5 t=retail u=TEST
> M US: Where should I put the new display of sunglasses?
? _ | listening.wh_question |
* Ask Anita; she's planning the layout.
- They're on sale this week.
- I'll put them on now.
= Trả lời gián tiếp: hỏi Anita.

// Part 3 — 13 conversations (2 three-speaker, graphics at 11-13)
@f12_p3_01 p=3 d=2 t=retail u=TEST
> W US: Hi, I'm looking for a coffee grinder. I saw one advertised in your flyer last week.
> M CA: That's the Brava model. It was so popular that we sold out in two days.
> W US: Oh, that's too bad. Will you be getting more?
> M CA: Yes, a shipment comes in Thursday. I can hold one for you if you leave your name and number.
? What is the woman looking for? | listening.detail |
* A kitchen appliance
- A coffee shop
- A store flyer
- A gift card
= Máy xay cà phê.
? What does the man say about the Brava model? | listening.detail |
* It sold out quickly.
- It has been discontinued.
- It is on sale this week.
- It is too expensive.
= Bán hết trong hai ngày.
? What does the man offer to do? | listening.offer |
* Reserve an item for the woman
- Give the woman a discount
- Deliver an item to her home
- Call another store
= Giữ một máy cho cô.
~ grinder, flyer

@f12_p3_02 p=3 d=2 t=office u=TEST
> M UK: Laura, I just got an e-mail from the building manager. The fire alarm will be tested at ten tomorrow morning.
> W AU: Tomorrow at ten? That's when I'm interviewing candidates for the analyst position.
> M UK: It should only take about fifteen minutes. You could start the interviews a little later.
> W AU: Good idea. I'll call the first candidate and ask her to come at ten thirty instead.
? What will happen tomorrow morning? | listening.detail |
* An alarm will be tested.
- A new manager will start.
- The building will be painted.
- A fire drill will be canceled.
= Kiểm tra chuông báo cháy lúc 10 giờ.
? What does the man suggest? | listening.suggestion |
* Starting some interviews later
- Moving to another building
- Canceling a meeting
- Hiring two analysts
= Bắt đầu phỏng vấn muộn hơn.
? What will the woman do next? | listening.next_action |
* Contact a job applicant
- E-mail the building manager
- Prepare interview questions
- Test the alarm
= Gọi ứng viên đầu tiên đổi giờ.
~ fire alarm, candidate

@f12_p3_03 p=3 d=3 t=manufacturing u=TEST
> M AU: Thanks for coming, Diane and Ji-ho. The quality team found scratches on some of the phone cases from yesterday's batch.
> W US: How many are affected?
> M AU: About two hundred out of five thousand.
> W CA: It could be the new conveyor belt. We installed it on Monday.
> M AU: Good point. Ji-ho, can you ask maintenance to inspect it this morning?
> W CA: I'll call them right away.
? What problem is being discussed? | listening.problem |
* Some products are damaged.
- A shipment is late.
- A machine was not delivered.
- A worker was injured.
= Vỏ điện thoại bị trầy.
? What does Ji-ho think may have caused the problem? | listening.reason |
* A newly installed belt
- A shortage of staff
- Poor packaging
- Low-quality materials
= Băng chuyền mới lắp hôm thứ Hai.
? What will Ji-ho do next? | listening.next_action |
* Contact the maintenance team
- Inspect the phone cases
- Stop the production line
- Order new materials
= Gọi bảo trì ngay.
~ batch, conveyor belt

@f12_p3_04 p=3 d=3 t=travel u=TEST
> W UK: Hello, I'm calling about my rental car reservation for next Tuesday. Could I change the pickup location?
> M US: Of course. Where would you like to pick it up?
> W UK: At the downtown office instead of the airport. I'm taking the train into the city.
> M US: No problem. Just note that the downtown office closes at six on weekdays.
> W UK: That's fine. My train arrives at two.
? What does the woman want to change? | listening.request |
* Where she will get a car
- The size of a vehicle
- The date of her trip
- Her method of payment
= Đổi địa điểm nhận xe.
? How will the woman travel to the city? | listening.detail |
* By train
- By plane
- By bus
- By taxi
= "I'm taking the train into the city."
? What does the man mention about the downtown office? | listening.detail |
* Its closing time
- Its new address
- Its parking fee
- Its weekend hours
= Đóng cửa lúc 6 giờ ngày thường.
~ pickup location, rental

@f12_p3_05 p=3 d=3 t=marketing u=TEST
> M CA: Fatima, have you seen the first designs for our new logo?
> W AU: I have. I like the green one with the leaf, but the letters are hard to read from a distance.
> M CA: I agree. That matters for signs on our delivery trucks.
> W AU: Let's ask the designer to try a bolder font.
> M CA: I'll send her an e-mail this afternoon with our comments.
? What are the speakers discussing? | listening.main_idea |
* Designs for a logo
- A delivery schedule
- A new truck
- A hiring decision
= Thiết kế logo mới.
? What concern does the woman have? | listening.problem |
* Some text is difficult to read.
- A color is too bright.
- The design is too expensive.
- The designer is late.
= Chữ khó đọc từ xa.
? What will the man do this afternoon? | listening.next_action |
* Send feedback to a designer
- Paint some trucks
- Meet with a client
- Choose a font himself
= Gửi e-mail góp ý.
~ logo, font

@f12_p3_06 p=3 d=3 t=finance u=TEST
> W US: Hi, Paul. I'm putting together next year's budget, and I need the cost of the software licenses for your team.
> M UK: Sure. We pay about three thousand a year for the design program.
> W US: Is that per user or for the whole team?
> M UK: For the whole team. But I'm hiring two more designers in March.
> W US: Then I'll check whether the price changes with more users.
? Why is the woman talking to the man? | listening.purpose |
* To gather budget information
- To sell some software
- To interview a designer
- To report an error
= Lập ngân sách năm sau.
? Why does the man say, "I'm hiring two more designers in March"? | listening.implied_meaning | d=5
* The number of users will increase.
- He needs help writing job ads.
- His team is too busy for training.
- He wants a larger office.
= Thêm người dùng → có thể đổi giá bản quyền.
? What will the woman do? | listening.next_action |
* Find out about pricing
- Post a job opening
- Cancel a license
- Meet the new designers
= Kiểm tra giá có thay đổi không.
~ license, budget

@f12_p3_07 p=3 d=3 t=dining u=TEST
> M AU: Welcome to Harbor Grill. Do you have a reservation?
> W CA: No, we don't. Is there a table for four available?
> M AU: Inside, there's a twenty-minute wait. But we have a table on the patio right now.
> W CA: It's a bit windy today. We'll wait for one inside.
> M AU: All right. You can have a drink at the bar while you wait. I'll call your name.
? Where most likely are the speakers? | listening.location |
* At a restaurant
- At a hotel
- At a bar supply store
- At a theater
= Harbor Grill, bàn cho bốn người.
? Why does the woman decline the man's offer? | listening.reason |
* The weather is unpleasant.
- The table is too small.
- She is in a hurry.
- She has a reservation elsewhere.
= Trời có gió.
? What does the man suggest? | listening.suggestion |
* Waiting at the bar
- Coming back later
- Ordering food to go
- Sitting on the patio
= Ngồi uống ở quầy bar trong lúc chờ.
~ patio, wait

@f12_p3_08 p=3 d=3 t=technology u=TEST
> W UK: Hi, this is the IT help desk returning your call. You said your laptop won't connect to the printer?
> M CA: That's right. I've restarted both, but nothing changed.
> W UK: Did you get the new laptop this week?
> M CA: Yes, on Tuesday.
> W UK: That explains it. New laptops need a printer driver installed. I can do it remotely if you give me ten minutes.
? Why did the woman call the man? | listening.purpose |
* To respond to a request for help
- To sell him a printer
- To schedule a meeting
- To ask about a laptop order
= Gọi lại theo yêu cầu hỗ trợ.
? What has the man already tried? | listening.detail |
* Restarting some devices
- Buying a new cable
- Calling the manufacturer
- Using another printer
= Đã khởi động lại cả hai.
? What does the woman offer to do? | listening.offer |
* Install some software from another location
- Bring the man a new laptop
- Replace the printer
- Visit the man's office
= Cài driver từ xa.
~ driver, remotely

@f12_p3_09 p=3 d=4 t=housing u=TEST
> M US: Hi, I'm calling about the apartment for rent on Willow Street. Is it still available?
> W AU: It is. It's a one-bedroom on the second floor with a balcony.
> M US: Great. Is parking included?
> W AU: There's street parking only. But the subway station is right on the corner.
> M US: Well, I sold my car last year.
> W AU: Then it's perfect for you. Would you like to see it tomorrow?
? What does the woman say about the apartment? | listening.detail |
* It has a balcony.
- It is on the top floor.
- It has two bedrooms.
- It was recently painted.
= Một phòng ngủ, tầng 2, có ban công.
? What does the man imply when he says, "I sold my car last year"? | listening.implied_meaning | d=5
* Parking is not important to him.
- He needs a ride to the apartment.
- He wants to buy a new car.
- He lives far from the subway.
= Không còn xe → chỗ đậu xe không quan trọng.
? What does the woman offer? | listening.offer |
* A visit to the apartment
- A lower rent
- A parking permit
- A subway pass
= Mời xem nhà ngày mai.
~ balcony, street parking

@f12_p3_10 p=3 d=4 t=events u=TEST
> W CA: Owen, Ruth, the registration numbers for the trade show are much higher than last year.
> M UK: That's great news. But will the hall have enough space for all the booths?
> W US: We could use the outdoor courtyard for food vendors. That would free up about twenty spaces inside.
> W CA: Good idea. But we'd need tents in case of rain.
> M UK: I know a rental company that has them. I'll get a quote.
? What are the speakers mainly discussing? | listening.main_idea |
* Planning for a trade show
- Hiring food vendors
- Repairing a hall
- Choosing a new venue
= Chuẩn bị hội chợ thương mại.
? What does Ruth suggest? | listening.suggestion |
* Moving some vendors outside
- Limiting registrations
- Renting a larger hall
- Holding the event over two days
= Đưa quầy đồ ăn ra sân ngoài.
? What will Owen do? | listening.next_action |
* Request a price from a company
- Contact food vendors
- Check the weather forecast
- Measure the courtyard
= Hỏi báo giá thuê lều.
~ booth, courtyard

@f12_p3_11 p=3 d=4 t=retail u=TEST
g: Store Directory — Level 2
g| Store | Category
g| Penn & Paper | Stationery
g| Lumo | Electronics
g| Trail Gear | Outdoor equipment
g| Kids Corner | Toys
> M CA: Excuse me, I'm trying to find a store that sells camping supplies. I need a new tent.
> W US: Sure. Go up the escalator to the second level. The store is right next to the food court.
> M CA: Thanks. Do you know if they have a sale on right now?
> W US: I'm not sure, but if you sign up for our mall's rewards app, you'll get coupons for many stores.
? What does the man need? | listening.detail |
* A tent
- A sleeping bag
- A backpack
- A pair of boots
= "I need a new tent."
? Look at the graphic. Which store will the man most likely visit? | listening.graphic | d=4
* Trail Gear
- Penn & Paper
- Lumo
- Kids Corner
= Đồ cắm trại → Outdoor equipment → Trail Gear.
? What does the woman recommend? | listening.suggestion |
* Signing up for an app
- Visiting the food court
- Asking a store clerk
- Coming back on the weekend
= Đăng ký ứng dụng tích điểm của trung tâm.
~ escalator, rewards

@f12_p3_12 p=3 d=4 t=office u=TEST
g: Printing Prices — per page
g| Type | Price
g| Black and white | $0.10
g| Color | $0.45
g| Color (glossy) | $0.80
g| Large poster | $12.00
> W AU: Hi, I need to print the handouts for our sales training on Friday.
> M US: Sure. How many copies?
> W AU: Fifty copies of a ten-page booklet. I was going to print them in color, but that might be too expensive.
> M US: Our standard color is quite reasonable. Glossy paper costs almost twice as much.
> W AU: Then I'll go with standard color. Can they be ready by Thursday afternoon?
? What event is the woman preparing for? | listening.detail |
* A training session
- A trade show
- A product launch
- A board meeting
= Buổi đào tạo bán hàng.
? Look at the graphic. How much will the woman pay per page? | listening.graphic | d=4
* $0.45
- $0.10
- $0.80
- $12.00
= Chọn màu thường → 0,45 đô/trang.
? What does the woman ask about? | listening.request |
* When an order will be finished
- How to pay online
- Whether delivery is free
- Which paper is thicker
= Có xong trước chiều thứ Năm không.
~ booklet, glossy

@f12_p3_13 p=3 d=5 t=transportation u=TEST
g: Parking Rates — City Center Garage
g| Time | Rate
g| Up to 1 hour | $4
g| Up to 3 hours | $9
g| Up to 6 hours | $15
g| All day | $22
> M UK: Hi, Grace. I'm driving to the client meeting downtown tomorrow. Is there parking near their office?
> W CA: There's the City Center Garage across the street. Their meetings usually last about two hours.
> M UK: OK. And I'll probably stay for lunch with them afterward.
> W CA: Then you'll be there longer than three hours. Just keep the receipt so you can be reimbursed.
? Where is the man going tomorrow? | listening.detail |
* To a client's office
- To an airport
- To a car dealer
- To a training center
= Họp với khách hàng ở trung tâm.
? Look at the graphic. How much will the man most likely pay for parking? | listening.graphic | d=4
* $15
- $4
- $9
- $22
= Họp 2 giờ + ăn trưa → hơn 3 giờ, dưới 6 giờ → 15 đô.
? What does the woman remind the man to do? | listening.request |
* Keep a receipt
- Leave early
- Book a table
- Bring a contract
= Giữ hóa đơn để được hoàn tiền.
~ garage, reimburse

// Part 4 — 10 talks (implied meaning in talks 1-8, graphics at 9-10)
@f12_p4_01 p=4 d=2 t=travel u=TEST
> M US: Good afternoon, passengers. This is your captain speaking. We've reached our cruising altitude, and the seat belt sign has been turned off. Our flight time to Vancouver today will be about four hours and fifteen minutes. In a few minutes, our flight attendants will be coming through the cabin with drinks and snacks. If you'd like a hot meal, you can order one using the screen on the seat in front of you.
? Where is the announcement being made? | listening.location |
* On an airplane
- On a train
- At a bus terminal
- On a ferry
= Cơ trưởng phát thanh.
? How long is the trip? | listening.detail |
* About four hours
- About two hours
- About six hours
- About forty-five minutes
= "four hours and fifteen minutes".
? How can listeners order a hot meal? | listening.detail |
* By using a screen
- By pressing a call button
- By asking at the front
- By filling out a card
= Dùng màn hình ghế trước.
~ cruising altitude, cabin

@f12_p4_02 p=4 d=3 t=office u=TEST
> W UK: Hi, everyone. Quick update before we start. The elevators on the east side of the building will be shut down tomorrow for inspection. That means you'll need to use the west elevators or the stairs. I know the west side gets crowded around nine. So, if you can, try to come in a bit earlier. Also, the coffee machine on our floor has finally been repaired.
? What will happen tomorrow? | listening.detail |
* Some elevators will be inspected.
- A new coffee machine will be installed.
- The office will close early.
- The stairs will be cleaned.
= Thang máy phía đông ngừng để kiểm tra.
? Why does the speaker say, "the west side gets crowded around nine"? | listening.implied_meaning | d=5
* To explain why staff should arrive early
- To complain about the building
- To suggest moving offices
- To announce a change in work hours
= Lý do khuyên đến sớm hơn.
? What does the speaker say about the coffee machine? | listening.detail |
* It has been fixed.
- It will be removed.
- It is being replaced.
- It is out of coffee.
= "has finally been repaired".
~ inspection, crowded

@f12_p4_03 p=4 d=3 t=media u=TEST
> M AU: You're listening to The Weekend Kitchen. Today's guest is Chef Lina Moretti, owner of the popular restaurant Olive Branch. Chef Moretti grew up on a farm, and she uses vegetables from local farms in all her dishes. Today, she'll show us how to make a simple summer soup with just five ingredients. And at the end of the show, we'll give away two copies of her new cookbook to listeners who call in.
? What is the main topic of the program? | listening.main_idea |
* Cooking
- Farming
- Travel
- Restaurant design
= Chương trình nấu ăn.
? What is mentioned about Chef Moretti? | listening.detail |
* She uses local produce.
- She recently opened a farm.
- She teaches cooking classes.
- She is writing her first book.
= Dùng rau củ từ nông trại địa phương.
? How can listeners receive a cookbook? | listening.detail |
* By calling the program
- By visiting a restaurant
- By sending an e-mail
- By buying a meal
= Gọi điện vào chương trình.
~ ingredient, give away

@f12_p4_04 p=4 d=3 t=retail u=TEST
> W CA: Hello, this message is for Mr. Daniel Brooks. This is Maya from Fairway Electronics. The television you ordered has arrived at our store. Since you chose in-store pickup, you can collect it any day between nine and seven. Please bring the order confirmation and a photo ID. And just a reminder, if you'd like us to mount the TV on your wall, we offer installation for an extra seventy-five dollars.
? Why is the speaker calling? | listening.purpose |
* To say an order is ready
- To confirm a delivery date
- To offer a refund
- To schedule a repair
= TV đã về cửa hàng.
? What should Mr. Brooks bring? | listening.request |
* Identification
- A credit card
- His old television
- A wall bracket
= Xác nhận đơn hàng và giấy tờ có ảnh.
? What does the speaker mention about installation? | listening.detail |
* It costs extra.
- It is included in the price.
- It must be booked online.
- It is not available.
= Thêm 75 đô.
~ mount, pickup

@f12_p4_05 p=4 d=3 t=hr u=TEST
> M UK: Good morning, and welcome to your first day at Carlton Insurance. My name is Victor, and I'll be leading today's orientation. This morning, we'll review company policies and set up your computer accounts. After lunch, you'll meet your team leaders. Now, there's a lot of information in your welcome packet. You don't need to read it all today. Do take a look at the section on benefits, though. You'll need to choose a health plan by Friday.
? Who most likely are the listeners? | listening.listener |
* New employees
- Insurance customers
- Team leaders
- Job applicants
= Ngày đầu đi làm.
? What will the listeners do after lunch? | listening.next_action |
* Meet their supervisors
- Set up computer accounts
- Take a test
- Tour the building
= Gặp trưởng nhóm.
? What does the speaker imply when he says, "Do take a look at the section on benefits, though"? | listening.implied_meaning | d=5
* One section is urgent.
- The packet contains errors.
- Benefits will change soon.
- The section is very short.
= Phần phúc lợi cần đọc sớm vì hạn chọn bảo hiểm thứ Sáu.
~ orientation, benefits

@f12_p4_06 p=4 d=3 t=finance u=TEST
> W US: Good evening, and thank you for attending this free workshop on saving for retirement. I'm Nora Hill, a financial planner with Ridge Partners. Tonight, I'll explain three simple ways to start saving, even on a small income. I'll talk for about forty minutes and then answer your questions. There are feedback forms on your chairs. Please fill one out before you leave so we can improve future workshops.
? What is the workshop about? | listening.main_idea |
* Saving money for the future
- Buying a home
- Starting a business
- Paying taxes
= Tiết kiệm cho hưu trí.
? Who is the speaker? | listening.speaker |
* A financial planner
- A bank teller
- A business owner
- A tax lawyer
= "a financial planner with Ridge Partners".
? What are listeners asked to do? | listening.request |
* Complete a form
- Register for a class
- Turn off their phones
- Ask questions during the talk
= Điền phiếu góp ý.
~ retirement, feedback

@f12_p4_07 p=4 d=4 t=transportation u=TEST
> M CA: Good morning. This is Kenji Sato with your WKTR traffic update. Traffic is moving slowly on Highway 12 this morning because of a broken-down truck near Exit 5. Crews are on the scene, but it may take an hour to clear. Drivers heading downtown should consider using Route 40 instead. And a reminder: the Lake Street bridge will be closed this weekend for painting. Next, we'll have the weather with Ana Price.
? What is causing a delay? | listening.reason |
* A vehicle has broken down.
- A bridge is being painted.
- The weather is bad.
- A road is being repaved.
= Xe tải chết máy gần lối ra số 5.
? Why does the speaker mention Route 40? | listening.suggestion |
* To suggest an alternative road
- To report an accident there
- To announce its closure
- To describe new construction
= Gợi ý đi đường khác.
? What will listeners hear next? | listening.next_action |
* A weather report
- A news interview
- Music
- An advertisement
= Tiếp theo là dự báo thời tiết.
~ broken-down, clear

@f12_p4_08 p=4 d=4 t=events u=TEST
> W AU: Welcome to the Hillcrest Garden Tour! Our first stop is the rose garden, which has over three hundred kinds of roses. Please stay on the paths, as some of the plants are very delicate. Photography is welcome, but we ask that you don't use a flash in the greenhouse. Oh, and the tour lasts about ninety minutes. The gift shop by the exit closes at four. Today's tour started a bit late.
? Who most likely is the speaker? | listening.speaker |
* A tour guide
- A photographer
- A gift shop clerk
- A gardener
= Hướng dẫn tham quan vườn.
? What are listeners asked not to do in the greenhouse? | listening.request |
* Use a flash
- Touch the plants
- Eat food
- Speak loudly
= Không dùng đèn flash.
? Why does the speaker say, "Today's tour started a bit late"? | listening.implied_meaning | d=5
* To warn that the gift shop may close before the tour ends
- To apologize for a scheduling error
- To explain why some stops are skipped
- To ask listeners to walk faster
= Tour 90 phút bắt đầu muộn → có thể kết thúc sau giờ cửa hàng đóng lúc 4.
~ delicate, greenhouse

@f12_p4_09 p=4 d=4 t=office u=TEST
g: Office Supply Order
g| Item | Quantity
g| Printer ink | 10
g| Sticky notes | 40
g| Folders | 200
g| Envelopes | 500
> M US: Hi, it's Leo from Kingsley Accounting. I placed an order with you yesterday, and I need to make a change. We actually have plenty of envelopes left, so please reduce that item to one hundred. Everything else on the order is correct. Also, could you deliver it on Wednesday instead of Tuesday? Our office will be closed on Tuesday for a holiday.
? Why is the speaker calling? | listening.purpose |
* To change an order
- To complain about a delivery
- To place a new order
- To ask for a catalog
= Sửa đơn hàng.
? Look at the graphic. Which quantity will be changed? | listening.graphic | d=4
* 500
- 10
- 40
- 200
= Phong bì → 500 giảm xuống 100.
? Why does the speaker want a different delivery day? | listening.reason |
* His office will be closed.
- He will be on a business trip.
- The order is too large.
- A new employee is starting.
= Thứ Ba nghỉ lễ.
~ envelope, reduce

@f12_p4_10 p=4 d=5 t=marketing u=TEST
g: Visitors to Website — Last Week
g| Day | Visitors
g| Monday | 2,100
g| Tuesday | 3,400
g| Wednesday | 1,800
g| Thursday | 2,600
> W UK: Thanks for joining this meeting. I want to talk about our website traffic from last week. As you can see, visits were highest on the day we sent out our e-mail newsletter. That shows how effective the newsletter is. So I'd like to start sending it twice a week instead of once. Jenny, could you draft a second newsletter by Friday? We'll look at the results next month.
? What is the speaker mainly discussing? | listening.main_idea |
* Website traffic
- A new product
- Staff schedules
- A customer complaint
= Lượng truy cập trang web.
? Look at the graphic. On which day was the newsletter sent? | listening.graphic | d=4
* Tuesday
- Monday
- Wednesday
- Thursday
= Ngày cao nhất → Thứ Ba (3,400).
? What is Jenny asked to do? | listening.request |
* Write a newsletter
- Update the website
- Count visitors
- Plan a meeting
= Soạn bản tin thứ hai trước thứ Sáu.
~ traffic, newsletter
