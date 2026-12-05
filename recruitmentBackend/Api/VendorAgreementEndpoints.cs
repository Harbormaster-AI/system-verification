
using recruitmentBackend.Service;
using recruitmentBackend.Domain;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Api;

public static class VendorAgreementEndpoints
{
    public static IEndpointRouteBuilder MapVendorAgreementEndpoints(this IEndpointRouteBuilder app)
    {
        var group = app.MapGroup("/api/vendorAgreement").WithTags("VendorAgreements");

        group.MapPost("/create", Create);
        group.MapPost("/get", Get);
        group.MapGet("/getAll", GetAll);
        group.MapPost("/update", Update);
        group.MapPost("/delete", Delete);

        group.MapPut("/assignOrganization", AssignOrganization);
        group.MapPut("/unassignOrganization", UnassignOrganization);
        group.MapPut("/assignAgency", AssignAgency);
        group.MapPut("/unassignAgency", UnassignAgency);


        return app;
    }

    private static async Task<IResult> Create(
        VendorAgreementRequest request,
        IVendorAgreementService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToVendorAgreement(request);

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
        VendorAgreementRequest request,
        IVendorAgreementService service,
        CancellationToken cancellationToken)
    {

        var model = mapRequestToVendorAgreement(request);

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
        IVendorAgreementService service,
        CancellationToken cancellationToken)
    {

        var vendorAgreement = await service.Get(identifier, cancellationToken);
        return vendorAgreement is null ? Results.NotFound() : Results.Ok(vendorAgreement);
    }


    private static async Task<IResult> GetAll(
        IVendorAgreementService service,
        CancellationToken cancellationToken)
    {

        var all = await service.GetAll(cancellationToken);
        return Results.Ok(all.Select(VendorAgreementResponse.FromModel));
    }

    private static async Task<IResult> Delete(
        IdentifierRequest identifier,
        IVendorAgreementService service,
        CancellationToken cancellationToken)
    {
        var deleted = await service.Delete(identifier, cancellationToken);
        return deleted ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignOrganization(
        AssociationRequest request,
        IVendorAgreementService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignOrganization(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignOrganization(
    AssociationRequest request,
    IVendorAgreementService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignOrganization(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> AssignAgency(
        AssociationRequest request,
        IVendorAgreementService service,
        CancellationToken cancellationToken)
    {
        var assigned = await service.AssignAgency(request, cancellationToken);
        return assigned ? Results.NoContent() : Results.NotFound();
    }

    private static async Task<IResult> UnassignAgency(
    AssociationRequest request,
    IVendorAgreementService service,
    CancellationToken cancellationToken)
    {
        var unassigned = await service.UnassignAgency(request, cancellationToken);
        return unassigned ? Results.NoContent() : Results.NotFound();
    }


    private static VendorAgreement mapRequestToVendorAgreement(VendorAgreementRequest request)
    {
        var model = new VendorAgreement
        {
            Id = request.Id,
            AgreementNumber = request.AgreementNumber,
            ActivePeriod = request.ActivePeriod,
            TermsUrl = request.TermsUrl,
        };
        return model;
    }

}
