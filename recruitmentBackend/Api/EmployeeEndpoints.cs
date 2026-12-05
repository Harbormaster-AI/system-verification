
using recruitmentBackend.Service;
using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Api;

public static class EmployeeEndpoints
{
    public static IEndpointRouteBuilder MapEmployeeEndpoints(this IEndpointRouteBuilder app)
    {
        var group = app.MapGroup("/api/employee").WithTags("Employees");

        group.MapPost("/create", Create);
        group.MapPost("/get", Get);
        group.MapGet("/getAll", GetAll);
        group.MapPost("/update", Update);
        group.MapPost("/delete", Delete);

        group.MapPut("/assignOrganization", AssignOrganization);
        group.MapPut("/unassignOrganization", UnassignOrganization);
        group.MapPut("/assignDepartment", AssignDepartment);
        group.MapPut("/unassignDepartment", UnassignDepartment);

        group.MapPut("/addToInterviewFeedbacks", AddToInterviewFeedbacks);
        group.MapPut("/removeFromInterviewFeedbacks", RemoveFromInterviewFeedbacks);

        group.MapPut("/addToReferralsMade", AddToReferralsMade);
        group.MapPut("/removeFromReferralsMade", RemoveFromReferralsMade);

        group.MapPut("/addToOfferApprovals", AddToOfferApprovals);
        group.MapPut("/removeFromOfferApprovals", RemoveFromOfferApprovals);


        return app;
    }

    private static async Task<IResult> Create(
        EmployeeRequest request,
        IEmployeeService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToEmployee(request);

        try
        {
            await service.Create(model, cancellationToken);
        }
        catch (InvalidOperationException ex)
        {
            return Results.BadRequest(new { error = ex.Message });
        }

        return Results.NoContent();
    }

    private static async Task<IResult> Update(
        EmployeeRequest request,
        IEmployeeService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToEmployee(request);

        try
        {
            var updated = await service.Update(model, cancellationToken);
            return updated ? Results.NoContent() : Results.NotFound();
        }
        catch (InvalidOperationException ex)
        {
            return Results.BadRequest(new { error = ex.Message });
        }
    }


    private static async Task<IResult> Get(
        IdentifierRequest identifier,
        IEmployeeService service,
        CancellationToken cancellationToken)
    {

        var employee = await service.Get(identifier, cancellationToken);
        return employee is null ? Results.NotFound() : Results.Ok(employee);
    }


    private static async Task<IResult> GetAll(
        IEmployeeService service,
        CancellationToken cancellationToken)
    {

        var all = await service.GetAll(cancellationToken);
        return Results.Ok(all.Select(EmployeeResponse.FromModel));
    }

    private static async Task<IResult> Delete(
        IdentifierRequest identifier,
        IEmployeeService service,
        CancellationToken cancellationToken)
    {
        var deleted = await service.Delete(identifier, cancellationToken);
        return deleted ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignOrganization(
        AssociationRequest request,
        IEmployeeService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignOrganization(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignOrganization(
    AssociationRequest request,
    IEmployeeService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignOrganization(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignDepartment(
        AssociationRequest request,
        IEmployeeService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignDepartment(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignDepartment(
    AssociationRequest request,
    IEmployeeService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignDepartment(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }


    private static async Task<IResult> AddToInterviewFeedbacks(
        MultipleAssociationRequest request,
        IEmployeeService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToInterviewFeedbacks(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromInterviewFeedbacks(
        MultipleAssociationRequest request,
        IEmployeeService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromInterviewFeedbacks(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static async Task<IResult> AddToReferralsMade(
        MultipleAssociationRequest request,
        IEmployeeService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToReferralsMade(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromReferralsMade(
        MultipleAssociationRequest request,
        IEmployeeService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromReferralsMade(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static async Task<IResult> AddToOfferApprovals(
        MultipleAssociationRequest request,
        IEmployeeService service,
        CancellationToken cancellationToken)
    {
        var addTo = await service.AddToOfferApprovals(request, cancellationToken);
        return addTo ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> RemoveFromOfferApprovals(
        MultipleAssociationRequest request,
        IEmployeeService service,
        CancellationToken cancellationToken)
    {
        var removeFrom = await service.RemoveFromOfferApprovals(request, cancellationToken);
        return removeFrom ? Results.NoContent() : Results.NotFound();
    }
    private static Employee mapRequestToEmployee(EmployeeRequest request)
    {
        var model = new Employee
        {
            Id = request.Id,
            FirstName = request.FirstName,
            LastName = request.LastName,
            Title = request.Title,
            Email = request.Email,
        };
        return model;
    }

}
