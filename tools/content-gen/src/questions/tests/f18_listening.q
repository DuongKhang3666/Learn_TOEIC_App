// Full test 18 — Listening (Parts 1-4). TEST usage: never shown in practice.
// Part 1 — 6 photographs
@f18_p1_01 p=1 d=1 t=shipping u=TEST img=f18_p1_01.jpg
img: A large dark-blue delivery truck is parked on a narrow city street. Bicycles are parked next to a sign post, and an orange traffic cone stands on the sidewalk.
? _ | listening.photo_state | person_absent
* A truck is parked on a street.
- A driver is unloading boxes from a truck.
- Some bicycles are being repaired.
- A traffic cone is being moved.
= Xe tải đậu trên phố. Không thấy người dỡ hàng.
~ delivery truck, traffic cone

@f18_p1_02 p=1 d=2 t=housing u=TEST img=f18_p1_02.jpg
img: A narrow street between old buildings has been dug up. Piles of dirt and metal fences line the work area, and red-and-white posts stand along the side.
? _ | listening.photo_state | person_absent
* A street is under construction.
- Some workers are paving a road.
- A fence is being painted.
- Cars are parked along the street.
= Con phố đang thi công; không có công nhân hay xe đậu.
~ dig up, fence

@f18_p1_03 p=1 d=2 t=dining u=TEST img=f18_p1_03.jpg
img: Many kinds of pastries and buns are displayed on black trays on a curved counter. Small price signs are placed beside the trays. A worker stands behind the counter in the background.
? _ | listening.photo_state | wrong_state
* Some baked goods have been arranged on trays.
- Some pastries are being taken out of an oven.
- A customer is paying for some bread.
- Some trays are stacked on the floor.
= Bánh xếp trên khay trên quầy.
~ baked goods, tray

@f18_p1_04 p=1 d=3 t=technology u=TEST img=f18_p1_04.jpg
img: Two men are sitting at a table covered with electronic equipment and cables. One man is typing on a laptop, and the other is holding a small device in his hands.
? _ | listening.photo_action |
* One of the men is using a laptop.
- The men are packing boxes.
- One of the men is talking on the phone.
- The men are shaking hands.
= Một người dùng laptop, người kia cầm thiết bị.
~ device, cable

@f18_p1_05 p=1 d=4 t=office u=TEST img=f18_p1_05.jpg
img: A person in a light blue shirt is holding a pen over a notebook next to an open laptop on a white desk. A small potted plant sits on the desk.
? _ | listening.photo_action | wrong_action
* A person is about to write in a notebook.
- A person is watering a plant.
- A person is closing a laptop.
- A person is tearing a page out of a notebook.
= Người cầm bút chuẩn bị viết vào sổ.
~ notebook, laptop

@f18_p1_06 p=1 d=5 t=health u=TEST img=f18_p1_06.jpg
img: Rows of wheelchairs and walkers are lined up near a yellow brick wall in an entrance area. A red bicycle is parked among them. No one is using them.
? _ | listening.photo_state | person_absent
* Some wheelchairs have been lined up in a row.
- A patient is being pushed in a wheelchair.
- Some wheelchairs are being folded.
- A nurse is fixing a bicycle.
= Xe lăn xếp hàng; không ai sử dụng.
~ wheelchair, walker

// Part 2 — 25 question-response items
@f18_p2_01 p=2 d=1 t=office u=TEST
> M AU: Who's responsible for ordering office supplies?
? _ | listening.wh_question | wrong_wh
* Kelly in the front office.
- Pens and paper.
- Every two weeks.
= Hỏi Who.

@f18_p2_02 p=2 d=1 t=events u=TEST
> W US: When does the photography exhibit open?
? _ | listening.wh_question | wrong_wh
* Next Saturday at ten.
- At the city gallery.
- I'll open the window.
= Hỏi When.

@f18_p2_03 p=2 d=1 t=transportation u=TEST
> M UK: Where should I park my car?
? _ | listening.wh_question | wrong_wh
* In the lot behind the building.
- For about two hours.
- It's a red car.
= Hỏi Where.

@f18_p2_04 p=2 d=1 t=dining u=TEST
> W CA: What's today's special?
? _ | listening.wh_question | wrong_wh
* Grilled chicken with rice.
- At seven this evening.
- It's very special to me.
= Hỏi What.

@f18_p2_05 p=2 d=2 t=finance u=TEST
> M US: Why are there so many people in the lobby this morning?
? _ | listening.wh_question | wrong_wh
* A tour group just arrived.
- Since eight o'clock.
- On the ground floor.
= Hỏi Why.

@f18_p2_06 p=2 d=2 t=retail u=TEST
> W AU: How long does the battery in this electric toothbrush last?
? _ | listening.wh_question | wrong_wh
* About two weeks on a full charge.
- It cleans very well.
- About forty dollars.
= Hỏi How long.

@f18_p2_07 p=2 d=2 t=hr u=TEST
> M CA: Which candidate did you choose for the sales position?
? _ | listening.wh_question |
* We haven't decided yet.
- The sales were good.
- Yes, I chose it.
= Trả lời gián tiếp: chưa quyết.

@f18_p2_08 p=2 d=2 t=technology u=TEST
> W UK: How do I connect to the conference room screen?
? _ | listening.wh_question | wrong_wh
* Use the cable on the table.
- It's a large screen.
- Room three.
= Hỏi How.

@f18_p2_09 p=2 d=2 t=travel u=TEST
> M AU: What time does the museum close on Sundays?
? _ | listening.wh_question | wrong_wh
* At five P.M.
- It's near the river.
- Fifteen dollars.
= Hỏi What time.

@f18_p2_10 p=2 d=3 t=manufacturing u=TEST
> W US: Whose turn is it to check the equipment this week?
? _ | listening.wh_question |
* The schedule is on the bulletin board.
- It's turned off.
- New equipment.
= Gián tiếp: xem lịch.

@f18_p2_11 p=2 d=2 t=office u=TEST
> M UK: Did you get the message I left on your desk?
? _ | listening.yes_no |
* Yes, I'll call the client back now.
- It's a large desk.
- Please leave it there.
= Có.

@f18_p2_12 p=2 d=2 t=housing u=TEST
> W CA: Is there a laundry room in this building?
? _ | listening.yes_no |
* It's in the basement.
- I washed it yesterday.
- A new building.
= Gián tiếp: ở tầng hầm.

@f18_p2_13 p=2 d=3 t=events u=TEST
> M US: Have the tickets for the concert gone on sale?
? _ | listening.yes_no | similar_sound
* They'll be available on Friday.
- The sale ends today.
- I'll go with you.
= Chưa, thứ Sáu.

@f18_p2_14 p=2 d=3 t=office u=TEST
> W AU: Should I send the report by e-mail or bring a printed copy?
? _ | listening.choice |
* E-mail is fine.
- Yes, you should.
- The printer is broken.
= Chọn e-mail.

@f18_p2_15 p=2 d=3 t=travel u=TEST
> M CA: Do you want an aisle seat or a window seat?
? _ | listening.choice |
* I don't mind either.
- Yes, I want one.
- It's a long flight.
= Không quan trọng.

@f18_p2_16 p=2 d=3 t=retail u=TEST
> W UK: Can you help me find a shirt in a smaller size?
? _ | listening.request |
* Of course. What size do you usually wear?
- It's a nice shirt.
- The store is small.
= Đồng ý giúp.

@f18_p2_17 p=2 d=3 t=shipping u=TEST
> M AU: Could you sign for this package, please?
? _ | listening.request |
* Sure, where should I sign?
- It's a big sign.
- I packed it myself.
= Đồng ý. "sign" danh từ là bẫy.

@f18_p2_18 p=2 d=3 t=marketing u=TEST
> W US: Why don't we offer free samples at the store opening?
? _ | listening.suggestion |
* Customers would like that.
- Because the store is closed.
- They're simple examples.
= Đồng ý.

@f18_p2_19 p=2 d=3 t=office u=TEST
> M UK: Let's ask Rebecca to lead the new project.
? _ | listening.suggestion |
* She's already very busy.
- The lead pencil is broken.
- A new projector.
= Phản đối gián tiếp.

@f18_p2_20 p=2 d=4 t=events u=TEST
> W CA: The keynote speaker's flight has been delayed.
? _ | listening.statement |
* Then let's move her talk to the afternoon.
- The flight was comfortable.
- She speaks three languages.
= Phản ứng xử lý.

@f18_p2_21 p=2 d=4 t=dining u=TEST
> M US: This restaurant is much busier than usual.
? _ | listening.statement |
* It was reviewed in the newspaper last week.
- I'm busy on Tuesday.
- A table by the window.
= Giải thích lý do đông.

@f18_p2_22 p=2 d=4 t=hr u=TEST
> W AU: Isn't Mr. Okoye starting his new job on Monday?
? _ | listening.negative_question |
* He decided to stay here instead.
- It's a good job.
- On the second floor.
= Không, ở lại.

@f18_p2_23 p=2 d=4 t=technology u=TEST
> M CA: Didn't the software company send us the license key?
? _ | listening.negative_question |
* Check the e-mail from yesterday.
- A new key for the door.
- The software is expensive.
= Gián tiếp: xem e-mail.

@f18_p2_24 p=2 d=5 t=finance u=TEST
> W UK: The budget meeting is still at two, isn't it?
? _ | listening.tag_question |
* It was pushed back an hour.
- Yes, the budget is large.
- I met him at two.
= Dời 1 giờ.

@f18_p2_25 p=2 d=5 t=travel u=TEST
> M US: Do you know whether the hotel has a gym?
? _ | listening.indirect_question |
* There's one on the top floor.
- I know the hotel manager.
- I go every morning.
= Có, tầng thượng.

// Part 3 — 13 conversations
@f18_p3_01 p=3 d=2 t=retail u=TEST
> W CA: Excuse me, do you sell phone chargers?
> M UK: Yes, they're over by the checkout counter. What kind of phone do you have?
> W CA: It's a Nexa Seven.
> M UK: Oh, we just sold the last one for that model. But we'll get more on Thursday.
? What is the woman looking for? | listening.detail |
* A phone charger
- A new phone
- A phone case
- Headphones
= Sạc điện thoại.
? Where are the items located? | listening.location |
* Near the checkout
- At the entrance
- In the back room
- On the second floor
= Gần quầy thanh toán.
? What does the man say about the item? | listening.detail |
* More will arrive on Thursday.
- It is on sale.
- It is no longer made.
- It is available online.
= Thứ Năm có hàng.
~ charger, checkout

@f18_p3_02 p=3 d=2 t=office u=TEST
> M AU: Hi, Grace. Did you get the new schedule for the cleaning crew?
> W US: Yes. They'll come in the evenings now instead of early in the morning.
> M AU: Good. The vacuum noise in the morning was a problem during our calls.
> W US: I agree. The change starts next week.
? What are the speakers discussing? | listening.main_idea |
* A cleaning schedule
- A new phone system
- A team meeting
- A job opening
= Lịch dọn dẹp.
? Why was the change made? | listening.reason |
* Noise disturbed phone calls.
- The cleaners asked for it.
- It saves money.
- The office opens later.
= Tiếng máy hút bụi.
? When will the change start? | listening.detail |
* Next week
- Today
- Tomorrow
- Next month
= Tuần sau.
~ cleaning crew, vacuum

@f18_p3_03 p=3 d=3 t=events u=TEST
> W UK: Hi, Tom, hi, Akira. Thanks for helping with the charity run on Sunday.
> M US: Happy to help. What should we do?
> M CA: I heard we need people at the water stations.
> W UK: Yes, that's right. Can you both be there by seven A.M.? I'll bring the T-shirts for all the volunteers.
? What event are the speakers preparing for? | listening.main_idea |
* A charity run
- A company picnic
- A music festival
- A sports award ceremony
= Chạy từ thiện.
? What will the men do? | listening.next_action |
* Work at water stations
- Run in the race
- Sell T-shirts
- Collect donations
= Ở trạm nước.
? What will the woman bring? | listening.detail |
* T-shirts
- Water bottles
- Maps
- Snacks
= Áo thun.
~ charity, volunteer

@f18_p3_04 p=3 d=3 t=travel u=TEST
> M UK: Good afternoon, I'm checking out of room 412.
> W AU: Thank you, Mr. Harris. Did you enjoy your stay?
> M UK: Yes, very much. But I see a charge for the minibar, and I didn't use it.
> W AU: I'm sorry about that. I'll remove it from your bill right away.
? Where does the conversation take place? | listening.location |
* At a hotel
- At an airport
- At a restaurant
- At a bank
= Khách sạn.
? What problem does the man mention? | listening.problem |
* An incorrect charge
- A noisy room
- A missing reservation
- A broken key
= Phí minibar sai.
? What will the woman do? | listening.next_action |
* Correct a bill
- Call a manager
- Give a discount
- Check the room
= Bỏ khoản phí.
~ check out, minibar

@f18_p3_05 p=3 d=3 t=manufacturing u=TEST
> W CA: Ben, the new packaging machine is running much faster than the old one.
> M US: That's great news. How many boxes can it pack per hour?
> W CA: About six hundred. That's almost twice as many.
> M US: Excellent. We should be able to finish the big order for Larson Foods ahead of schedule.
? What are the speakers discussing? | listening.main_idea |
* A new machine
- A delivery delay
- A new client
- A safety rule
= Máy đóng gói mới.
? How many boxes can the machine pack per hour? | listening.detail |
* About six hundred
- About three hundred
- About two hundred
- About one thousand
= Khoảng 600.
? What does the man say about an order? | listening.detail |
* It may be completed early.
- It was canceled.
- It will be late.
- It is too large.
= Xong trước hạn.
~ packaging, ahead of schedule

@f18_p3_06 p=3 d=4 t=housing u=TEST
> W US: Hi, I'm calling because the heater in my apartment isn't working. It's really cold.
> M AU: I'm sorry to hear that. Our repair person is busy until Friday.
> W US: Friday? That's three days away.
> M AU: I understand. I'll bring you a portable heater this afternoon.
? What problem does the woman report? | listening.problem |
* A heater is broken.
- A window will not close.
- The water is cold.
- The rent is too high.
= Máy sưởi hỏng.
? What does the woman imply when she says, "That's three days away"? | listening.implied_meaning | d=5
* She thinks the wait is too long.
- She will be away on Friday.
- She wants to pay later.
- She already fixed the problem.
= Chờ quá lâu.
? What will the man do this afternoon? | listening.next_action |
* Bring a temporary heater
- Call a repair company
- Lower the rent
- Inspect the building
= Mang máy sưởi di động.
~ portable, heater

@f18_p3_07 p=3 d=3 t=dining u=TEST
> M CA: Hi, I'd like to book a table for six for Saturday at eight.
> W UK: I'm afraid we're fully booked at eight. Would seven or nine work?
> M CA: Seven is fine. Also, one of our guests is vegetarian.
> W UK: No problem. We have several vegetarian dishes on our menu.
? What does the man want to do? | listening.purpose |
* Make a reservation
- Order takeout
- Cancel a booking
- Apply for a job
= Đặt bàn.
? What time will the man's group most likely arrive? | listening.inference |
* At seven
- At six
- At eight
- At nine
= Chọn 7 giờ.
? What does the man mention about a guest? | listening.detail |
* The guest does not eat meat.
- The guest will arrive late.
- The guest has a birthday.
- The guest needs a wheelchair.
= Ăn chay.
~ fully booked, vegetarian

@f18_p3_08 p=3 d=4 t=finance u=TEST
> W AU: Ryan, I've been reviewing our supplier invoices. We've been paying Delta Paper more than other companies charge.
> M UK: Really? By how much?
> W AU: About fifteen percent. I've found another supplier with the same quality.
> M UK: Then let's ask Delta for a lower price first. They've been reliable for years.
? What did the woman discover? | listening.detail |
* A supplier's prices are high.
- An invoice was not paid.
- An order is missing.
- A product is damaged.
= Giá cao hơn 15%.
? Why does the man want to contact Delta Paper first? | listening.reason |
* The company has been dependable.
- It is located nearby.
- It offers free delivery.
- Its contract is ending.
= Đáng tin cậy nhiều năm.
? What will the speakers most likely do next? | listening.next_action |
* Negotiate a price
- Cancel a contract
- Hire an accountant
- Change a product
= Đề nghị giảm giá.
~ supplier, reliable

@f18_p3_09 p=3 d=4 t=office u=TEST
> M US: Lisa, the client wants the presentation moved to tomorrow morning.
> W CA: Tomorrow? We haven't finished the charts.
> M US: I know. Can you work on them tonight?
> W CA: I have my daughter's school concert at six.
> M US: Oh, of course. Then I'll do the charts myself.
? What problem does the man mention? | listening.problem |
* A deadline has moved earlier.
- A client has canceled a contract.
- A presentation was lost.
- A meeting room is unavailable.
= Thuyết trình dời lên sớm.
? Why does the woman say, "I have my daughter's school concert at six"? | listening.implied_meaning | d=5
* She cannot work this evening.
- She wants the man to come.
- She will be late tomorrow.
- She needs to leave the office now.
= Không làm tối nay được.
? What will the man do? | listening.next_action |
* Finish the charts
- Call the client
- Reschedule the meeting
- Attend a concert
= Tự làm biểu đồ.
~ chart, client

@f18_p3_10 p=3 d=4 t=transportation u=TEST
> W UK: Thanks for coming, Mark and Elena. The city wants to add more bicycle lanes downtown.
> M US: That could reduce traffic. But some shop owners are worried about losing parking spaces.
> W CA: We could hold a public meeting so they can share their opinions.
> W UK: Good idea. Elena, please find a date and a location.
? What is the main topic of the conversation? | listening.main_idea |
* A plan for bicycle lanes
- A new parking garage
- A shopping center
- A bus schedule
= Làn xe đạp.
? What are some shop owners worried about? | listening.problem |
* Losing parking spaces
- Higher rent
- Noise
- Fewer tourists
= Mất chỗ đậu xe.
? What will Elena do? | listening.next_action |
* Arrange a meeting
- Talk to shop owners
- Draw a map
- Write a report
= Tìm ngày và địa điểm họp.
~ bicycle lane, public meeting

@f18_p3_11 p=3 d=4 t=retail u=TEST
g: Coffee Maker Comparison
g| Model | Cups | Price
g| Basic | 4 | $40
g| Home | 8 | $65
g| Family | 10 | $90
g| Office | 14 | $150
> M CA: Excuse me, I'm looking for a coffee maker for my office. There are about twelve of us.
> W US: Then you'll need one that makes at least twelve cups.
> M CA: Right. And it can't cost more than two hundred dollars.
> W US: Then this one is your only choice. It also has a timer.
? Who is the man buying the coffee maker for? | listening.detail |
* His coworkers
- His family
- A restaurant
- A hotel
= Văn phòng 12 người.
? Look at the graphic. How much will the man pay? | listening.graphic | d=4
* $150
- $40
- $65
- $90
= Cần ≥12 cốc → Office 150 đô.
? What feature does the woman mention? | listening.detail |
* A timer
- A water filter
- A milk frother
- A warranty
= Có hẹn giờ.
~ timer, comparison

@f18_p3_12 p=3 d=5 t=hr u=TEST
g: Training Sessions — June
g| Date | Topic
g| June 3 | Customer Service
g| June 10 | Time Management
g| June 17 | Leadership
g| June 24 | Data Security
> W AU: Hi, Omar. Have you signed up for any of the training sessions this month?
> M UK: Not yet. I'm thinking about the one on leadership, but I'll be at a conference that week.
> W AU: That's too bad. What about the session the following week?
> M UK: That's a good idea. Our team handles a lot of customer files, so it would be useful.
? Why can't the man attend the session he wanted? | listening.reason |
* He will be at a conference.
- It is fully booked.
- It has been canceled.
- He is on vacation.
= Dự hội nghị tuần đó.
? Look at the graphic. When will the man most likely attend a session? | listening.graphic | d=4
* June 24
- June 3
- June 10
- June 17
= Tuần sau buổi Leadership → 24/6, Data Security.
? What does the man say about his team? | listening.detail |
* It handles many customer files.
- It is growing quickly.
- It works from home.
- It needs a new leader.
= Xử lý nhiều hồ sơ khách hàng.
~ sign up, data security

@f18_p3_13 p=3 d=5 t=travel u=TEST
g: Gate Information
g| Flight | Destination | Gate
g| AR 202 | Madrid | B4
g| AR 315 | Rome | B7
g| AR 418 | Paris | C2
g| AR 520 | Lisbon | C9
> W CA: Excuse me, my flight to Rome is on the board, but I can't find the gate.
> M AU: Let me see. That flight has just been moved to the gate next to the Paris flight. It's C3. Go straight and turn left at the café.
> W CA: Thank you. Is there time to buy something to eat?
> M AU: Yes, boarding begins in forty minutes.
? Where most likely is the man? | listening.location |
* At an airport
- At a train station
- At a hotel
- At a travel agency
= Sân bay.
? Look at the graphic. Which gate number on the board is no longer correct? | listening.graphic | d=4
* B7
- B4
- C2
- C9
= Chuyến Rome chuyển sang C3 → B7 không còn đúng.
? When does boarding begin? | listening.detail |
* In forty minutes
- In fourteen minutes
- In four minutes
- In one hour
= 40 phút nữa.
~ boarding, gate

// Part 4 — 10 talks
@f18_p4_01 p=4 d=2 t=retail u=TEST
> M US: Good evening, shoppers. Our store will close in fifteen minutes. Please bring your final purchases to the checkout. Don't forget that our big summer sale begins tomorrow morning at eight, with discounts of up to fifty percent on outdoor furniture. Members of our rewards club can shop one hour early, starting at seven.
? What is the purpose of the announcement? | listening.purpose |
* To tell shoppers the store is closing soon
- To announce a new store
- To introduce a rewards club
- To report a lost item
= Sắp đóng cửa.
? What will begin tomorrow? | listening.detail |
* A sale
- A renovation
- A cooking class
- A job fair
= Đợt giảm giá hè.
? What can rewards club members do? | listening.detail |
* Shop early
- Get free delivery
- Return items without a receipt
- Receive a gift
= Mua sớm 1 giờ.
~ checkout, outdoor furniture

@f18_p4_02 p=4 d=3 t=office u=TEST
> W UK: Hi, Kevin. It's Sandra from the print shop. Your business cards are ready, but there's a small problem. The phone number on the cards doesn't match the one you wrote on the order form. Well, I didn't want to print five hundred cards with a mistake. Please call me back and tell me which number is correct.
? Who is the speaker? | listening.speaker |
* A print shop employee
- A receptionist
- A phone salesperson
- A designer
= Nhân viên tiệm in.
? What problem does the speaker mention? | listening.problem |
* A phone number does not match.
- Some cards were lost.
- The order was late.
- The price was wrong.
= Số điện thoại không khớp.
? Why does the speaker say, "I didn't want to print five hundred cards with a mistake"? | listening.implied_meaning | d=5
* To explain why she has not finished the job
- To complain about the cost
- To ask for a larger order
- To apologize for an error
= Giải thích vì sao chưa in.
~ business card, order form

@f18_p4_03 p=4 d=3 t=media u=TEST
> M AU: This is Weekend Travel on Radio Six. Today, I'm joined by Hannah Lee, who has written guidebooks about more than twenty countries. Her new book is about traveling by train across Europe. Hannah will tell us how to plan a rail trip on a small budget. After the interview, we'll give away three copies of her book to listeners who call in.
? Who is Hannah Lee? | listening.detail |
* A travel writer
- A train driver
- A tour guide
- A radio host
= Tác giả sách hướng dẫn du lịch.
? What is Hannah Lee's new book about? | listening.detail |
* Train travel in Europe
- Budget hotels
- Cooking abroad
- Learning languages
= Đi tàu khắp châu Âu.
? What will some listeners receive? | listening.detail |
* Copies of a book
- Train tickets
- Travel bags
- Hotel vouchers
= Ba cuốn sách.
~ guidebook, give away

@f18_p4_04 p=4 d=3 t=health u=TEST
> W US: Thank you for calling Riverside Medical Center. Our offices are now closed. Our regular hours are Monday through Friday, eight A.M. to six P.M. To make an appointment, please use our website or call back during office hours. If this is an emergency, please hang up and call your local emergency number.
? What type of business recorded the message? | listening.speaker |
* A medical center
- A pharmacy
- A fitness club
- An insurance company
= Trung tâm y tế.
? What are the regular hours? | listening.detail |
* 8 A.M. to 6 P.M. on weekdays
- 9 A.M. to 5 P.M. every day
- 8 A.M. to noon on Saturdays
- 24 hours a day
= Thứ Hai–Sáu, 8–18 giờ.
? How can listeners make an appointment? | listening.detail |
* Through a website
- By leaving a message
- By sending a letter
- By visiting at night
= Qua website.
~ appointment, emergency

@f18_p4_05 p=4 d=4 t=manufacturing u=TEST
> M CA: Good morning, team. I want to share some news. Our factory passed the safety inspection last week with no problems. That's the first time in five years. I know everyone has worked hard on this. To say thank you, the company is providing lunch for all staff on Friday. Please let your supervisor know if you have any dietary needs.
? What is the speaker mainly talking about? | listening.main_idea |
* The results of an inspection
- A new safety rule
- A change in lunch hours
- A factory opening
= Kết quả kiểm tra an toàn.
? Why does the speaker say, "That's the first time in five years"? | listening.implied_meaning | d=5
* To emphasize that the result is unusual
- To complain about past inspections
- To explain a delay
- To introduce a new supervisor
= Nhấn mạnh thành tích hiếm có.
? What will happen on Friday? | listening.detail |
* Lunch will be provided.
- Another inspection will be held.
- The factory will close early.
- A training will take place.
= Bữa trưa miễn phí.
~ inspection, dietary

@f18_p4_06 p=4 d=3 t=travel u=TEST
> W AU: Welcome to the Old Harbor walking tour. My name is Clare. Over the next ninety minutes, we'll visit the fish market, the lighthouse, and the harbor museum. The path along the water can be slippery, so please watch your step. At the end of the tour, you'll receive a coupon for a free coffee at the Harbor Café.
? How long will the tour last? | listening.detail |
* Ninety minutes
- Thirty minutes
- Two hours
- One hour
= 90 phút.
? What does the speaker warn about? | listening.detail |
* A slippery path
- Heavy traffic
- Bad weather
- Closed buildings
= Đường trơn.
? What will listeners receive at the end of the tour? | listening.detail |
* A coupon
- A map
- A souvenir
- A ticket
= Phiếu cà phê miễn phí.
~ lighthouse, slippery

@f18_p4_07 p=4 d=4 t=technology u=TEST
> M UK: Hello, everyone. I'm here to introduce Taskline, the new project management software we'll start using next month. With Taskline, you can share files, assign tasks, and track deadlines all in one place. Each department will receive a two-hour training session next week. Please check your e-mail for the time of your department's session.
? What is the speaker introducing? | listening.main_idea |
* A software program
- A new department
- A project manager
- A training center
= Phần mềm quản lý dự án.
? What can users do with the product? | listening.detail |
* Assign tasks
- Make video calls
- Order supplies
- Pay invoices
= Giao việc, chia sẻ tệp.
? How will listeners learn their training time? | listening.detail |
* By checking their e-mail
- By asking a manager
- By looking at a notice board
- By calling the speaker
= Xem e-mail.
~ assign, track

@f18_p4_08 p=4 d=4 t=events u=TEST
> W CA: Good evening, and welcome to the annual Chamber of Commerce dinner. Before we begin, I have a quick announcement. Due to the storm, our guest speaker, Mayor Collins, is unable to attend tonight. But we're very lucky. Her deputy, Mr. Ali, has agreed to speak in her place. Dinner will be served right after his speech.
? What is the purpose of the event? | listening.main_idea |
* An annual dinner
- A city election
- A weather briefing
- A charity auction
= Tiệc thường niên.
? Why is Mayor Collins unable to attend? | listening.reason |
* There is a storm.
- She is ill.
- She is traveling abroad.
- She has another event.
= Do bão.
? What does the speaker mean when she says, "But we're very lucky"? | listening.implied_meaning | d=5
* A replacement speaker is available.
- The weather has improved.
- The dinner is free tonight.
- Many guests have arrived.
= Có người thay thế.
~ deputy, in her place

@f18_p4_09 p=4 d=4 t=office u=TEST
g: Floor Plan — Third Floor
g| Room | Use
g| 301 | Copy room
g| 302 | Kitchen
g| 303 | Meeting room
g| 304 | Storage
> M US: Hi, everyone. Just a reminder about this week's changes. The meeting room on our floor is being painted, so all meetings will be held in the storage room next to it, which has been cleared out. Also, the kitchen will get a new refrigerator on Wednesday, so please take your food home by Tuesday evening.
? Look at the graphic. Where will meetings be held this week? | listening.graphic | d=4
* Room 304
- Room 301
- Room 302
- Room 303
= Phòng kho cạnh phòng họp → 304.
? Why is the meeting room unavailable? | listening.reason |
* It is being painted.
- It is too small.
- It is being cleaned.
- It has no projector.
= Đang sơn.
? What are listeners asked to do by Tuesday evening? | listening.request |
* Remove their food from the kitchen
- Book a meeting room
- Clean their desks
- Order supplies
= Mang đồ ăn về.
~ floor plan, clear out

@f18_p4_10 p=4 d=5 t=finance u=TEST
g: Monthly Spending — Marketing Department
g| Category | Amount
g| Advertising | $12,000
g| Events | $8,500
g| Travel | $6,200
g| Printing | $3,100
> W UK: Let's review our department's spending for last month. Advertising was our biggest expense, which we expected. But I'm surprised by the second-largest category. We only held one small event last month, so I'd like to know why it cost so much. Paolo, could you look into the receipts and report back on Monday?
? What is the speaker reviewing? | listening.main_idea |
* Department expenses
- Sales figures
- Event schedules
- Travel plans
= Chi tiêu phòng ban.
? Look at the graphic. Which amount surprised the speaker? | listening.graphic | d=4
* $8,500
- $12,000
- $6,200
- $3,100
= Lớn thứ hai → Events 8.500 đô.
? What is Paolo asked to do? | listening.request |
* Check some receipts
- Plan an event
- Reduce advertising costs
- Book a trip
= Kiểm tra hóa đơn.
~ expense, look into
