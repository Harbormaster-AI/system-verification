
using recruitmentBackend.Service;
using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Api;

public static class EmploymentEndpoints
{
    public static IEndpointRouteBuilder MapEmploymentEndpoints(this IEndpointRouteBuilder app)
    {
        var group = app.MapGroup("/api/employment").WithTags("Employments");

        group.MapPost("/create", Create);
        group.MapPost("/get", Get);
        group.MapGet("/getAll", GetAll);
        group.MapPost("/update", Update);
        group.MapPost("/delete", Delete);

        group.MapPut("/assignOffer", AssignOffer);
        group.MapPut("/unassignOffer", UnassignOffer);
        group.MapPut("/assignCandidate", AssignCandidate);
        group.MapPut("/unassignCandidate", UnassignCandidate);
        group.MapPut("/assignOrganization", AssignOrganization);
        group.MapPut("/unassignOrganization", UnassignOrganization);
        group.MapPut("/assignDepartment", AssignDepartment);
        group.MapPut("/unassignDepartment", UnassignDepartment);


        return app;
    }

    private static async Task<IResult> Create(
        EmploymentRequest request,
        IEmploymentService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToEmployment(request);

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
        EmploymentRequest request,
        IEmploymentService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToEmployment(request);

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
        IEmploymentService service,
        CancellationToken cancellationToken)
    {

        var employment = await service.Get(identifier, cancellationToken);
        return employment is null ? Results.NotFound() : Results.Ok(employment);
    }


    private static async Task<IResult> GetAll(
        IEmploymentService service,
        CancellationToken cancellationToken)
    {

        var all = await service.GetAll(cancellationToken);
        return Results.Ok(all.Select(EmploymentResponse.FromModel));
    }

    private static async Task<IResult> Delete(
        IdentifierRequest identifier,
        IEmploymentService service,
        CancellationToken cancellationToken)
    {
        var deleted = await service.Delete(identifier, cancellationToken);
        return deleted ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignOffer(
        AssociationRequest request,
        IEmploymentService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignOffer(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignOffer(
    AssociationRequest request,
    IEmploymentService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignOffer(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignCandidate(
        AssociationRequest request,
        IEmploymentService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignCandidate(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignCandidate(
    AssociationRequest request,
    IEmploymentService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignCandidate(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignOrganization(
        AssociationRequest request,
        IEmploymentService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignOrganization(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignOrganization(
    AssociationRequest request,
    IEmploymentService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignOrganization(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignDepartment(
        AssociationRequest request,
        IEmploymentService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignDepartment(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignDepartment(
    AssociationRequest request,
    IEmploymentService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignDepartment(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }


    private static Employment mapRequestToEmployment(EmploymentRequest request)
    {
        var model = new Employment
        {
            Id = request.Id,
            EmployeeNumber = request.EmployeeNumber,
            JobTitle = request.JobTitle,
            StartDate = request.StartDate,
            EndDate = request.EndDate,
            EmploymentType = request.EmploymentType,
        };
        return model;
    }

}
